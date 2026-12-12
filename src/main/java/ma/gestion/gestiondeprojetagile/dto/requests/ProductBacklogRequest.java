package ma.gestion.gestiondeprojetagile.dto.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductBacklogRequest(
        @NotBlank(message = "Le nom est obligatoire") String nom,
        @NotNull(message = "projetId est obligatoire") Long projetId) {}