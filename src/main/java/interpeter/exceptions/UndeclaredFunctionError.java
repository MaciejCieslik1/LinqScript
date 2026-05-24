package interpeter.exceptions;

public class UndeclaredFunctionError extends RuntimeException {
    public UndeclaredFunctionError(String message) {
        super(message);
    }
}
