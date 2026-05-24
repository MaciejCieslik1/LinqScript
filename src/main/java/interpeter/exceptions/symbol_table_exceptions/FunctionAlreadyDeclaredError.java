package interpeter.exceptions.symbol_table_exceptions;

public class FunctionAlreadyDeclaredError extends RuntimeException {
    public FunctionAlreadyDeclaredError(String message) {
        super(message);
    }
}
