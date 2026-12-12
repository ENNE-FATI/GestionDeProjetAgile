package ma.gestion.gestiondeprojetagile.dto;

public record EpicResponse(Long id, String titre, String description, boolean parDefaut, Long productBacklogId) {}