package lexer.exceptions;

public class UnterminatedElementError extends LexicalError {
    public UnterminatedElementError(String filename, int line, int column, String communicate) {
        super(filename, line, column, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "UnterminatedElementError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
