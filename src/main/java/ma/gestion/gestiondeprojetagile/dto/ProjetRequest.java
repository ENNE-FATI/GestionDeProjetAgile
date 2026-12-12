package ma.gestion.gestiondeprojetagile.dto;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;

public record ProjetRequest(
        @NotBlank(message = "Le nom est obligatoire") String nom,
        String description,
        LocalDate dateDebut) {}