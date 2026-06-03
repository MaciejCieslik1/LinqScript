package interpeter.exceptions.symbol_table_exceptions;

import interpeter.exceptions.LinqScriptError;

public class FunctionAlreadyDeclaredError extends LinqScriptError {
    public FunctionAlreadyDeclaredError(String message) {
        super(message);
    }
}
