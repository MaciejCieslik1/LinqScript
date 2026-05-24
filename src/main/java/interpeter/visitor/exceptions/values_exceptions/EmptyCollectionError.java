package interpeter.visitor.exceptions.values_exceptions;

public class EmptyCollectionError extends Exception {
    public EmptyCollectionError(String communicate) {
        super(communicate);
    }
}
