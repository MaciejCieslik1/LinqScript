package interpeter.exceptions.values_exceptions;

public class DuplicateKeyError extends RuntimeException {
    public DuplicateKeyError(String message) {
        super(message);
    }
}
