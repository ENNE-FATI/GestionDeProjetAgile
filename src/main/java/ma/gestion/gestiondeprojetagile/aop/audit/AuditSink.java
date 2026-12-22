package ma.gestion.gestiondeprojetagile.aop.audit;

/**
 * Destination d'un événement d'audit (pattern Observer / Strategy).
 * Pour envoyer l'audit ailleurs (base de données, fichier, message...), il suffit de créer un
 * nouveau @Component qui implémente cette interface : AuditAspect n'est jamais modifié (Open/Closed).
 */
public interface AuditSink {
    void record(AuditEvent event);
}