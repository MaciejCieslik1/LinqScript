package lexer.exceptions;

public class StringTooLongError extends LexicalError {
    public StringTooLongError(String filename, int line, int column, String communicate) {
        super(filename, line, column, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "StringTooLongError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
