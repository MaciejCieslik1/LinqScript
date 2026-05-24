package interpeter.exceptions.symbol_table_exceptions;

public class VariableRedefinitionError extends RuntimeException {
    public VariableRedefinitionError(String message) {
        super(message);
    }
}
