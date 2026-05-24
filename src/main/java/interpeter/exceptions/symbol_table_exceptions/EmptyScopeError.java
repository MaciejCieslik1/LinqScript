package interpeter.exceptions.symbol_table_exceptions;

public class EmptyScopeError extends RuntimeException {
    public EmptyScopeError(String message) {
        super(message);
    }
}
