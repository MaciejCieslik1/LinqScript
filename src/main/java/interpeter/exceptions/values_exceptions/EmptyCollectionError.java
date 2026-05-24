package interpeter.exceptions.values_exceptions;

public class EmptyCollectionError extends RuntimeException {
    public EmptyCollectionError(String communicate) {
        super(communicate);
    }
}
