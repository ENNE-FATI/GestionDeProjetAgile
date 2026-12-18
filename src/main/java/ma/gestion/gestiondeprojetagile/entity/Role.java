package ma.gestion.gestiondeprojetagile.entity;

import jakarta.persistence.*;
import lombok.*;
import ma.gestion.gestiondeprojetagile.enums.TypeRole;

@Entity
// Un seul rôle par utilisateur et par projet (aussi garanti en base de données)
@Table(uniqueConstraints = @UniqueConstraint(name = "uk_role_user_projet", columnNames = {"user_id", "projet_id"}))
@Getter @Setter @Builder @NoArgsConstructor @AllArgsConstructor
public class Role {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private TypeRole type;

    @ManyToOne(optional = false)
    private User user;

    @ManyToOne(optional = false)
    private Projet projet;
}