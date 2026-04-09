package lexer.exceptions;

public class IdentifierTooLongError extends LexicalError {
    public IdentifierTooLongError(String filename, int line, int column, String communicate) {
        super(filename, line, column, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidTokenError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
