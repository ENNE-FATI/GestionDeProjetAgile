package ma.gestion.gestiondeprojetagile.aop.aspect;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import ma.gestion.gestiondeprojetagile.aop.AopProperties;
import ma.gestion.gestiondeprojetagile.aop.pointcut.ApplicationPointcuts;
import ma.gestion.gestiondeprojetagile.aop.support.JoinPointDescriber;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

import java.util.concurrent.TimeUnit;

/**
 * Mesure la durée de chaque appel métier et signale les appels lents.
 * Seuil : app.aop.performance.slow-threshold-ms. Désactivable avec app.aop.performance.enabled=false.
 */
@Aspect @Component @Order(20) @RequiredArgsConstructor @Slf4j
@ConditionalOnProperty(prefix = "app.aop.performance", name = "enabled", havingValue = "true", matchIfMissing = true)
public class PerformanceAspect {

    private final AopProperties properties;

    @Around(ApplicationPointcuts.BUSINESS_SERVICE)
    public Object measure(ProceedingJoinPoint pjp) throws Throwable {
        long start = System.nanoTime();
        try {
            return pjp.proceed();
        } finally {
            long elapsedMs = TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - start);
            long threshold = properties.getPerformance().getSlowThresholdMs();
            if (elapsedMs >= threshold) {
                log.warn("Appel lent : {} a pris {} ms (seuil {} ms)", JoinPointDescriber.describe(pjp), elapsedMs, threshold);
            } else {
                log.debug("{} : {} ms", JoinPointDescriber.describe(pjp), elapsedMs);
            }
        }
    }
}