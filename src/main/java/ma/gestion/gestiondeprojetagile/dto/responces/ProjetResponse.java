package ma.gestion.gestiondeprojetagile.dto.responces;

import java.time.LocalDate;

public record ProjetResponse(Long id, String nom, String description, LocalDate dateDebut) {}