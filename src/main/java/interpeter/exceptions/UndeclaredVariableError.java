package interpeter.exceptions;

public class UndeclaredVariableError extends RuntimeException {
    public UndeclaredVariableError(String message) {
        super(message);
    }
}
