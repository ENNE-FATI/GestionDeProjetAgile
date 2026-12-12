package ma.gestion.gestiondeprojetagile.dto;

import jakarta.validation.constraints.NotNull;
import ma.gestion.gestiondeprojetagile.enums.Statut;

public record StatutRequest(@NotNull(message = "Le statut est obligatoire") Statut statut) {}