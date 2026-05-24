package interpeter.exceptions.values_exceptions;

public class KeyNotFoundError extends RuntimeException {
    public KeyNotFoundError(String message) {
        super(message);
    }
}
