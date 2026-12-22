package ma.gestion.gestiondeprojetagile.aop.audit;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

/** Écrit l'audit dans les logs, sous le logger dédié "AUDIT" (filtrable par niveau). */
@Component
@Slf4j(topic = "AUDIT")
public class LogAuditSink implements AuditSink {

    @Override
    public void record(AuditEvent event) {
        log.info("user={} | {}.{} | id={} | args=[{}]",
                event.user(), event.entity(), event.action(), event.entityId(), event.details());
    }
}