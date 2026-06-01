package interpeter.exceptions.values_exceptions;

import interpeter.exceptions.LinqScriptError;

public class KeyNotFoundError extends LinqScriptError {
    public KeyNotFoundError(String message) {
        super(message);
    }
}
