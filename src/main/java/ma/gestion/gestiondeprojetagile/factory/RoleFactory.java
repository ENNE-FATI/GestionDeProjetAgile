package ma.gestion.gestiondeprojetagile.factory;

import ma.gestion.gestiondeprojetagile.entity.Projet;
import ma.gestion.gestiondeprojetagile.entity.Role;
import ma.gestion.gestiondeprojetagile.entity.User;
import ma.gestion.gestiondeprojetagile.enums.TypeRole;
import org.springframework.stereotype.Component;

// Pattern Factory : fabrique l'appartenance (utilisateur, projet, rôle)
@Component
public class RoleFactory {
    public Role creer(User user, Projet projet, TypeRole type) {
        return Role.builder().user(user).projet(projet).type(type).build();
    }
}