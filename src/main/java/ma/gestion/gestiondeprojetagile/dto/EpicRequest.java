package ma.gestion.gestiondeprojetagile.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record EpicRequest(
        @NotBlank(message = "Le titre est obligatoire") String titre,
        String description,
        @NotNull(message = "productBacklogId est obligatoire") Long productBacklogId) {}