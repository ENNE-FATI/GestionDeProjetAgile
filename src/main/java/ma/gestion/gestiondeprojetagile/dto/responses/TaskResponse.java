package ma.gestion.gestiondeprojetagile.dto.responses;

import ma.gestion.gestiondeprojetagile.enums.Statut;

public record TaskResponse(Long id, String titre, String description, Statut statut,
                           Long userStoryId, Long assigneAId) {}