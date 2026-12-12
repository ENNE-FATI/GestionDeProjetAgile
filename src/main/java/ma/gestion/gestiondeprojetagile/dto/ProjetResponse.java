package ma.gestion.gestiondeprojetagile.dto;

import java.time.LocalDate;

public record ProjetResponse(Long id, String nom, String description, LocalDate dateDebut) {}