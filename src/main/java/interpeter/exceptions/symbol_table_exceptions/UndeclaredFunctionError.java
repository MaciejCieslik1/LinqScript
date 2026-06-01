package interpeter.exceptions.symbol_table_exceptions;

import interpeter.exceptions.LinqScriptError;

public class UndeclaredFunctionError extends LinqScriptError {
    public UndeclaredFunctionError(String message) {
        super(message);
    }
}
