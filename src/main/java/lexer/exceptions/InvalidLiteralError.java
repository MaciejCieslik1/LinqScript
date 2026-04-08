package lexer.exceptions;

public class InvalidLiteralError extends LexicalError {
    public InvalidLiteralError(String filename, int line, int column, String communicate) {
        super(filename, line, column, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidLiteralError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
