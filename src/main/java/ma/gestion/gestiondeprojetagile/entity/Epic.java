package ma.gestion.gestiondeprojetagile.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity @Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Epic {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private String description;
    // true = Epic par défaut (reçoit les User Stories sans Epic)
    private boolean parDefaut;
    @ManyToOne(optional = false)
    private ProductBacklog productBacklog;
}