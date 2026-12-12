package ma.gestion.gestiondeprojetagile.dto.responces;

public record EpicResponse(Long id, String titre, String description, boolean parDefaut, Long productBacklogId) {}