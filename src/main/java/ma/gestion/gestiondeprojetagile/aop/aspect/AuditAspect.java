package ma.gestion.gestiondeprojetagile.aop.aspect;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.gestion.gestiondeprojetagile.aop.audit.AuditEvent;
import ma.gestion.gestiondeprojetagile.aop.audit.AuditEventFactory;
import ma.gestion.gestiondeprojetagile.aop.audit.AuditSink;
import ma.gestion.gestiondeprojetagile.aop.pointcut.ApplicationPointcuts;
import ma.gestion.gestiondeprojetagile.aop.support.JoinPointDescriber;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.AnnotatedElementUtils;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.lang.reflect.Method;
import java.util.List;

/**
 * Audit des opérations d'ÉCRITURE : toute méthode métier @Transactional qui n'est pas readOnly.
 * Aucun service n'a besoin d'être modifié : une nouvelle méthode d'écriture est auditée automatiquement.
 *
 * L'ordre (30) place cet aspect AVANT la transaction : il s'exécute après le commit,
 * donc seules les opérations réellement enregistrées en base sont auditées.
 * Désactivable avec app.aop.audit.enabled=false.
 */
@Aspect @Component @Order(30) @RequiredArgsConstructor @Slf4j
@ConditionalOnProperty(prefix = "app.aop.audit", name = "enabled", havingValue = "true", matchIfMissing = true)
public class AuditAspect {

    private final AuditEventFactory factory;
    private final List<AuditSink> sinks;   // Spring injecte tous les AuditSink existants

    @AfterReturning(pointcut = ApplicationPointcuts.TRANSACTIONAL_BUSINESS, returning = "result")
    public void audit(JoinPoint joinPoint, Object result) {
        if (isReadOnly(joinPoint)) {
            return;
        }
        AuditEvent event = factory.create(joinPoint, result);
        sinks.forEach(sink -> publish(sink, event));
    }

    // Un échec d'audit ne doit jamais faire échouer l'opération métier
    private void publish(AuditSink sink, AuditEvent event) {
        try {
            sink.record(event);
        } catch (RuntimeException ex) {
            log.error("Échec de l'audit via {}", sink.getClass().getSimpleName(), ex);
        }
    }

    private boolean isReadOnly(JoinPoint joinPoint) {
        Method method = JoinPointDescriber.method(joinPoint);
        Transactional tx = AnnotatedElementUtils.findMergedAnnotation(method, Transactional.class);
        if (tx == null) {
            tx = AnnotatedElementUtils.findMergedAnnotation(JoinPointDescriber.targetClass(joinPoint), Transactional.class);
        }
        return tx != null && tx.readOnly();
    }
}