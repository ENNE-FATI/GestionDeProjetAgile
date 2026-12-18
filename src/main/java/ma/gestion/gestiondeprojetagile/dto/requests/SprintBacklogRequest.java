package ma.gestion.gestiondeprojetagile.dto.requests;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record SprintBacklogRequest(
        @NotBlank(message = "Le nom est obligatoire") String nom,
        String objectif,
        @NotNull(message = "dateDebut est obligatoire") LocalDate dateDebut,
        @NotNull(message = "dateFin est obligatoire") LocalDate dateFin,
        @NotNull(message = "projetId est obligatoire") Long projetId) {}