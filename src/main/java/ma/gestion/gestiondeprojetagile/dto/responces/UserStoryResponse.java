package ma.gestion.gestiondeprojetagile.dto.responces;

import ma.gestion.gestiondeprojetagile.enums.MoSCoW;
import ma.gestion.gestiondeprojetagile.enums.Statut;

public record UserStoryResponse(
        Long id, String titre, String description, String criteresAcceptation,
        Integer storyPoints, MoSCoW priorite, Statut statut,
        Long productBacklogId, Long epicId, String epicTitre) {}