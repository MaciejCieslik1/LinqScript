package interpeter.exceptions;

public class VariableRedefinitionError extends RuntimeException {
    public VariableRedefinitionError(String message) {
        super(message);
    }
}
