package interpeter.exceptions;

public class EmptyScopeError extends RuntimeException {
    public EmptyScopeError(String message) {
        super(message);
    }
}
