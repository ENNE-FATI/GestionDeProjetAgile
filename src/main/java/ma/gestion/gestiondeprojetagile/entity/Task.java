package ma.gestion.gestiondeprojetagile.entity;

import jakarta.persistence.*;
import lombok.*;
import ma.gestion.gestiondeprojetagile.enums.Statut;

@Entity @Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Task {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String description;

    @Builder.Default
    @Enumerated(EnumType.STRING)
    private Statut statut = Statut.TO_DO;

    @ManyToOne(optional = false)
    private UserStory userStory;

    // Développeur assigné (optionnel)
    @ManyToOne
    private User assigneA;
}