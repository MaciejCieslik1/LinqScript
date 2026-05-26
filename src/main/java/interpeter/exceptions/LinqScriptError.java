package interpeter.exceptions;

public class LinqScriptError extends RuntimeException {
    public LinqScriptError(String message) {
        super(message);
    }
}
