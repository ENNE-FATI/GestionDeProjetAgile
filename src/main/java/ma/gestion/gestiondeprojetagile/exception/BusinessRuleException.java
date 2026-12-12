package ma.gestion.gestiondeprojetagile.exception;

import org.springframework.http.HttpStatus;

public class BusinessRuleException extends AgileException {
    public BusinessRuleException(String message) {
        super(message, HttpStatus.CONFLICT);
    }
}