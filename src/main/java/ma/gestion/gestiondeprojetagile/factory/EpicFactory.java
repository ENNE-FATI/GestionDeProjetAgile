package ma.gestion.gestiondeprojetagile.factory;

import ma.gestion.gestiondeprojetagile.entity.Epic;
import ma.gestion.gestiondeprojetagile.entity.ProductBacklog;
import org.springframework.stereotype.Component;

// Pattern Factory : un seul endroit sait fabriquer l'Epic par défaut
@Component
public class EpicFactory {
    public Epic creerParDefaut(ProductBacklog backlog) {
        return Epic.builder()
                .titre("Epic par défaut")
                .description("Reçoit les User Stories sans Epic")
                .parDefaut(true)
                .productBacklog(backlog)
                .build();
    }
}