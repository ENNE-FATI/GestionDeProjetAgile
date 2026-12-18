package ma.gestion.gestiondeprojetagile.dto.requests;

import jakarta.validation.constraints.NotNull;
import ma.gestion.gestiondeprojetagile.enums.TypeRole;

public record MembreRequest(
        @NotNull(message = "userId est obligatoire") Long userId,
        @NotNull(message = "Le rôle est obligatoire") TypeRole role) {}