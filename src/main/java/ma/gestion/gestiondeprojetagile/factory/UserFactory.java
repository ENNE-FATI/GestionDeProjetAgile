package ma.gestion.gestiondeprojetagile.factory;

import ma.gestion.gestiondeprojetagile.dto.requests.RegisterRequest;
import ma.gestion.gestiondeprojetagile.entity.User;
import org.springframework.stereotype.Component;

// Pattern Factory : un seul endroit sait fabriquer un User à partir d'une inscription.
// Il reçoit le mot de passe DÉJÀ haché : la factory ne voit jamais le mot de passe en clair.
@Component
public class UserFactory {
    public User creer(RegisterRequest r, String motDePasseHache) {
        return User.builder()
                .username(r.username())
                .password(motDePasseHache)
                .nom(r.nom())
                .prenom(r.prenom())
                .email(r.email())
                .build();
    }
}