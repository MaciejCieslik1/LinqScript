package interpeter.exceptions.symbol_table_exceptions;

public class UndeclaredFunctionError extends RuntimeException {
    public UndeclaredFunctionError(String message) {
        super(message);
    }
}
