package ma.gestion.gestiondeprojetagile.aop;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.Set;

/**
 * Paramètres de l'AOP lus dans application.properties (préfixe app.aop).
 * Changer un seuil ou une liste de champs sensibles ne demande aucune modification de code.
 */
@Getter @Setter
@ConfigurationProperties(prefix = "app.aop")
public class AopProperties {

    // Champs dont la valeur est remplacée par *** dans les logs et l'audit
    private Set<String> sensitiveFields = Set.of("password", "token", "secret");

    private final Performance performance = new Performance();

    @Getter @Setter
    public static class Performance {
        // Au-delà de ce seuil, l'appel est signalé comme lent (WARN)
        private long slowThresholdMs = 500;
    }
}