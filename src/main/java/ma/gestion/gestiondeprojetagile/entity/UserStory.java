package ma.gestion.gestiondeprojetagile.entity;

import jakarta.persistence.*;
import lombok.*;
import ma.gestion.gestiondeprojetagile.enums.MoSCoW;
import ma.gestion.gestiondeprojetagile.enums.Statut;

@Entity @Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class UserStory {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String description;
    private String criteresAcceptation;
    private Integer storyPoints;

    @Enumerated(EnumType.STRING)
    private MoSCoW priorite;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private Statut statut = Statut.TO_DO;

    // Jamais nul : Epic choisi, sinon Epic par défaut
    @ManyToOne(optional = false)
    private Epic epic;

    // Nul tant que la User Story n'est pas dans un sprint
    @ManyToOne
    private SprintBacklog sprintBacklog;
}