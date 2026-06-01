package interpeter.exceptions.symbol_table_exceptions;

import interpeter.exceptions.LinqScriptError;

public class EmptyScopeError extends LinqScriptError {
    public EmptyScopeError(String message) {
        super(message);
    }
}
