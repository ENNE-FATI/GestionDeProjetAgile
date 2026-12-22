package ma.gestion.gestiondeprojetagile.aop.support;

import ma.gestion.gestiondeprojetagile.security.CustomUserDetails;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

/** Fournit l'identité de l'utilisateur connecté (lue dans le SecurityContext rempli par le filtre JWT). */
@Component
public class CurrentUserProvider {

    public static final String ANONYMOUS = "anonymous";

    // Exemple : "salma#3" ; "anonymous" si personne n'est connecté (inscription, login...)
    public String currentUser() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth != null && auth.isAuthenticated() && auth.getPrincipal() instanceof CustomUserDetails user) {
            return user.getUsername() + "#" + user.getId();
        }
        return ANONYMOUS;
    }
}