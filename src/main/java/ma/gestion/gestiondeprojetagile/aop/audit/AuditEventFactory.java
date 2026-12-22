package ma.gestion.gestiondeprojetagile.aop.audit;

import lombok.RequiredArgsConstructor;
import ma.gestion.gestiondeprojetagile.aop.support.ArgumentFormatter;
import ma.gestion.gestiondeprojetagile.aop.support.CurrentUserProvider;
import ma.gestion.gestiondeprojetagile.aop.support.JoinPointDescriber;
import org.aspectj.lang.JoinPoint;
import org.springframework.stereotype.Component;
import org.springframework.util.ReflectionUtils;

import java.lang.reflect.Method;
import java.lang.reflect.RecordComponent;
import java.time.Instant;
import java.util.Arrays;

/** Factory : construit un AuditEvent à partir d'un appel intercepté (même esprit que EpicFactory). */
@Component @RequiredArgsConstructor
public class AuditEventFactory {

    private final ArgumentFormatter formatter;
    private final CurrentUserProvider currentUser;

    public AuditEvent create(JoinPoint joinPoint, Object result) {
        return new AuditEvent(
                Instant.now(),
                currentUser.currentUser(),
                entityName(joinPoint),
                joinPoint.getSignature().getName(),
                entityId(joinPoint, result),
                formatter.format(joinPoint.getArgs()));
    }

    // EpicServiceImpl -> Epic ; UserStoryServiceImpl -> UserStory ; AuthService -> Auth
    private String entityName(JoinPoint joinPoint) {
        return JoinPointDescriber.targetClass(joinPoint).getSimpleName().replaceAll("(ServiceImpl|Service)$", "");
    }

    // Id de l'objet retourné s'il en a un (record avec un champ id), sinon premier argument de type Long
    private Object entityId(JoinPoint joinPoint, Object result) {
        if (result != null && result.getClass().isRecord()) {
            for (RecordComponent component : result.getClass().getRecordComponents()) {
                if ("id".equals(component.getName())) {
                    Method accessor = component.getAccessor();
                    ReflectionUtils.makeAccessible(accessor);
                    return ReflectionUtils.invokeMethod(accessor, result);
                }
            }
        }
        return Arrays.stream(joinPoint.getArgs()).filter(Long.class::isInstance).findFirst().orElse(null);
    }
}