package interpeter.exceptions.values_exceptions;

import interpeter.exceptions.LinqScriptError;

public class IndexOutOfBoundError extends LinqScriptError {
    public IndexOutOfBoundError(String message) {
        super(message);
    }
}
