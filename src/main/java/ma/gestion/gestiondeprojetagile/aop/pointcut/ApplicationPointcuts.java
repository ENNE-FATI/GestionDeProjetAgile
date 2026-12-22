package ma.gestion.gestiondeprojetagile.aop.pointcut;

/**
 * Définition UNIQUE des points d'interception (pointcuts) de l'application.
 * Les pointcuts ciblent des packages et non des classes : tout nouveau service ou controller
 * est automatiquement couvert, sans modifier les aspects (principe Open/Closed).
 */
public final class ApplicationPointcuts {

    private ApplicationPointcuts() {}

    private static final String BASE = "ma.gestion.gestiondeprojetagile";

    // Toutes les implémentations de services (Projet, Epic, UserStory, Task, Membre...)
    public static final String SERVICE_IMPL = "within(" + BASE + ".service.impl..*)";

    // AuthService est une classe concrète placée directement dans le package service
    public static final String AUTH_SERVICE = "within(" + BASE + ".service.AuthService)";

    // Couche métier = services + authentification
    public static final String BUSINESS_SERVICE = "(" + SERVICE_IMPL + " || " + AUTH_SERVICE + ")";

    // Tous les controllers REST
    public static final String CONTROLLER = "within(" + BASE + ".controller..*)";

    // Méthodes (ou classes) transactionnelles
    private static final String TRANSACTIONAL =
            "(@annotation(org.springframework.transaction.annotation.Transactional)"
                    + " || @within(org.springframework.transaction.annotation.Transactional))";

    // Méthodes métier transactionnelles : candidates à l'audit
    public static final String TRANSACTIONAL_BUSINESS = BUSINESS_SERVICE + " && " + TRANSACTIONAL;
}