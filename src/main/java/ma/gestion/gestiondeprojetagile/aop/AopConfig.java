package ma.gestion.gestiondeprojetagile.aop;

import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Configuration;

/**
 * Point d'entrée de la configuration AOP.
 * Le proxy AspectJ est activé automatiquement par Spring Boot dès que le starter AOP est présent.
 */
@Configuration
@EnableConfigurationProperties(AopProperties.class)
public class AopConfig {
}