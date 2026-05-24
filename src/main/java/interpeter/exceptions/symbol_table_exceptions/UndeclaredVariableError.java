package interpeter.exceptions.symbol_table_exceptions;

public class UndeclaredVariableError extends RuntimeException {
    public UndeclaredVariableError(String message) {
        super(message);
    }
}
