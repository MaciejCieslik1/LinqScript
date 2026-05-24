package interpeter.visitor.exceptions.values_exceptions;

public class CollectionTypeError extends RuntimeException {
    public CollectionTypeError(String message) {
        super(message);
    }
}
