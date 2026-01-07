package ma.cabinetMed.repository.api.Exceptions;

public class UtilisateurException extends RuntimeException {
    public UtilisateurException(String message) {
        super(message);
    }

    public UtilisateurException(String message, Throwable cause) {
        super(message, cause);
    }
}
