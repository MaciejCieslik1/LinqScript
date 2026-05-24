package interpeter.exceptions;

public class FunctionAlreadyDeclaredError extends RuntimeException {
    public FunctionAlreadyDeclaredError(String message) {
        super(message);
    }
}
