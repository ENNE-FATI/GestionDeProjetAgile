package ma.gestion.gestiondeprojetagile.dto.requests;

import jakarta.validation.constraints.NotNull;
import ma.gestion.gestiondeprojetagile.enums.MoSCoW;

public record PrioriteRequest(@NotNull(message = "La priorité est obligatoire") MoSCoW priorite) {}