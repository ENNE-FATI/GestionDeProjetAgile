package ma.gestion.gestiondeprojetagile.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "utilisateur") // "user" est un mot réservé en SQL
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class User {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String prenom;
    @Column(unique = true)
    private String email;
}