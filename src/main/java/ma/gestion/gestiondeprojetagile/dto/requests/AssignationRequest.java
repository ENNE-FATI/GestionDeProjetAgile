package ma.gestion.gestiondeprojetagile.dto.requests;

import jakarta.validation.constraints.NotNull;

public record AssignationRequest(@NotNull(message = "userId est obligatoire") Long userId) {}