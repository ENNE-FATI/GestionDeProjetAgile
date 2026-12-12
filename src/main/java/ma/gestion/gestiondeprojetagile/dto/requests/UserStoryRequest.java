package ma.gestion.gestiondeprojetagile.dto.requests;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import ma.gestion.gestiondeprojetagile.enums.MoSCoW;
import ma.gestion.gestiondeprojetagile.enums.Statut;

public record UserStoryRequest(
        @NotBlank(message = "Le titre est obligatoire") String titre,
        String description,
        String criteresAcceptation,
        @Min(value = 0, message = "Les story points doivent être positifs") Integer storyPoints,
        @NotNull(message = "La priorité est obligatoire") MoSCoW priorite,
        Statut statut,
        @NotNull(message = "productBacklogId est obligatoire") Long productBacklogId,
        Long epicId) {}