package ma.gestion.gestiondeprojetagile.exception;

import org.springframework.http.HttpStatus;

public class ResourceNotFoundException extends AgileException {
    public ResourceNotFoundException(String entite, Long id) {
        super(entite + " introuvable avec l'id " + id, HttpStatus.NOT_FOUND);
    }
}