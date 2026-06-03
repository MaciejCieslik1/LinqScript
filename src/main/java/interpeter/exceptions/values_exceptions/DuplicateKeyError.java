package interpeter.exceptions.values_exceptions;

import interpeter.exceptions.LinqScriptError;

public class DuplicateKeyError extends LinqScriptError {
    public DuplicateKeyError(String message) {
        super(message);
    }
}
