package ma.gestion.gestiondeprojetagile.dto.responses;

import ma.gestion.gestiondeprojetagile.enums.TypeRole;

public record MembreResponse(Long userId, String username, String nom, String prenom, TypeRole role) {}