package ma.cabinetMed.repository.api.Exceptions;

public class DaoException extends RuntimeException {
    public DaoException(String msg) {
        super(msg);
    }

    public DaoException(String message, Exception cause) {
        super(message, cause);
    }
}
