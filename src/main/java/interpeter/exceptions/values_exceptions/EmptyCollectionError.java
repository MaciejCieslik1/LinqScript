package interpeter.exceptions.values_exceptions;

import interpeter.exceptions.LinqScriptError;

public class EmptyCollectionError extends LinqScriptError {
    public EmptyCollectionError(String communicate) {
        super(communicate);
    }
}
