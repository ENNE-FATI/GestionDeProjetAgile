package ma.gestion.gestiondeprojetagile.aop.audit;

import java.time.Instant;

/** Trace d'une opération d'écriture réussie : qui a fait quoi, sur quel objet, avec quels paramètres. */
public record AuditEvent(Instant timestamp, String user, String entity, String action,
                         Object entityId, String details) {}