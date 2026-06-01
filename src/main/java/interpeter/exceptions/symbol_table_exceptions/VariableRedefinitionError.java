package interpeter.exceptions.symbol_table_exceptions;

import interpeter.exceptions.LinqScriptError;

public class VariableRedefinitionError extends LinqScriptError {
    public VariableRedefinitionError(String message) {
        super(message);
    }
}
