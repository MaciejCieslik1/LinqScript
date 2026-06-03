package interpeter.exceptions.symbol_table_exceptions;

import interpeter.exceptions.LinqScriptError;

public class UndeclaredVariableError extends LinqScriptError {
    public UndeclaredVariableError(String message) {
        super(message);
    }
}
