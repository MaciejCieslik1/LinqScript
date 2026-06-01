package interpeter.exceptions.values_exceptions;

import interpeter.exceptions.LinqScriptError;

public class CollectionTypeError extends LinqScriptError {
    public CollectionTypeError(String message) {
        super(message);
    }
}
