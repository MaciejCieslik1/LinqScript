package interpeter.exceptions.symbol_table_exceptions;

import interpeter.exceptions.LinqScriptError;

public class InvalidConversionError extends LinqScriptError {
    public InvalidConversionError(String message) {
        super(message);
    }
}
