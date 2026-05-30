package interpeter.exceptions.symbol_table_exceptions;

public class InvalidConversionError extends RuntimeException {
    public InvalidConversionError(String message) {
        super(message);
    }
}
