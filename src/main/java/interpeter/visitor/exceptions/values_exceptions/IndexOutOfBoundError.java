package interpeter.visitor.exceptions.values_exceptions;

public class IndexOutOfBoundError extends RuntimeException {
    public IndexOutOfBoundError(String message) {
        super(message);
    }
}
