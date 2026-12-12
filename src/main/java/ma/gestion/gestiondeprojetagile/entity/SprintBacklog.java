package ma.gestion.gestiondeprojetagile.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;

@Entity @Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class SprintBacklog {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String objectif;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    @ManyToOne(optional = false)
    private Projet projet;
}