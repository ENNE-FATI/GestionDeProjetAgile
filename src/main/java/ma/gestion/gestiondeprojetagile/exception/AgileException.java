package ma.gestion.gestiondeprojetagile.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class AgileException extends RuntimeException {
    private final HttpStatus status;

    protected AgileException(String message, HttpStatus status) {
        super(message);
        this.status = status;
    }
}