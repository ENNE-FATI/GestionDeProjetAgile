package ma.gestion.gestiondeprojetagile.aop.aspect;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.gestion.gestiondeprojetagile.aop.pointcut.ApplicationPointcuts;
import ma.gestion.gestiondeprojetagile.aop.support.ArgumentFormatter;
import ma.gestion.gestiondeprojetagile.aop.support.CurrentUserProvider;
import ma.gestion.gestiondeprojetagile.aop.support.JoinPointDescriber;
import ma.gestion.gestiondeprojetagile.exception.AgileException;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.util.Collection;
import java.util.concurrent.TimeUnit;

/**
 * Journalisation transversale : requêtes HTTP (controllers) et appels métier (services).
 * Désactivable avec app.aop.logging.enabled=false.
 */
@Aspect @Component @Order(10) @RequiredArgsConstructor @Slf4j
@ConditionalOnProperty(prefix = "app.aop.logging", name = "enabled", havingValue = "true", matchIfMissing = true)
public class LoggingAspect {

    private final ArgumentFormatter formatter;
    private final CurrentUserProvider currentUser;

    // Niveau HTTP : une ligne à l'arrivée, une ligne au retour avec le code et la durée.
    // Les arguments ne sont pas affichés ici (ils peuvent contenir un mot de passe).
    @Around(ApplicationPointcuts.CONTROLLER)
    public Object logHttpRequest(ProceedingJoinPoint pjp) throws Throwable {
        String request = describeRequest();
        long start = System.nanoTime();
        log.info("--> {} [user={}] {}", request, currentUser.currentUser(), JoinPointDescriber.describe(pjp));
        try {
            Object result = pjp.proceed();
            log.info("<-- {} {} ({} ms)", request, statusOf(result), elapsedMs(start));
            return result;
        } catch (Throwable ex) {
            log.info("<-- {} ERREUR {} ({} ms)", request, ex.getClass().getSimpleName(), elapsedMs(start));
            throw ex;
        }
    }

    // Niveau métier : entrée/sortie en DEBUG ; erreur métier en WARN ; erreur inattendue en ERROR avec stacktrace
    @Around(ApplicationPointcuts.BUSINESS_SERVICE)
    public Object logServiceCall(ProceedingJoinPoint pjp) throws Throwable {
        String method = JoinPointDescriber.describe(pjp);
        if (log.isDebugEnabled()) {
            log.debug("> {}({})", method, formatter.format(pjp.getArgs()));
        }
        try {
            Object result = pjp.proceed();
            if (log.isDebugEnabled()) {
                log.debug("< {} -> {}", method, summarize(result));
            }
            return result;
        } catch (AgileException ex) {
            log.warn("! {} : {} ({})", method, ex.getMessage(), ex.getStatus());
            throw ex;
        } catch (Throwable ex) {
            log.error("! {} : erreur inattendue", method, ex);
            throw ex;
        }
    }

    private String describeRequest() {
        if (RequestContextHolder.getRequestAttributes() instanceof ServletRequestAttributes attributes) {
            HttpServletRequest request = attributes.getRequest();
            String query = request.getQueryString() == null ? "" : "?" + request.getQueryString();
            return request.getMethod() + " " + request.getRequestURI() + query;
        }
        return "-";
    }

    private String statusOf(Object result) {
        return result instanceof ResponseEntity<?> response ? String.valueOf(response.getStatusCode().value()) : "200";
    }

    private String summarize(Object result) {
        if (result == null) {
            return "void";
        }
        if (result instanceof Collection<?> collection) {
            return "Collection[" + collection.size() + "]";
        }
        return result.getClass().getSimpleName();
    }

    private long elapsedMs(long startNanos) {
        return TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - startNanos);
    }
}