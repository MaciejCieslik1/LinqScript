package lexer.exceptions;

public class NumberOverflowError extends LexicalError {
    public NumberOverflowError(String filename, int line, int column, String communicate) {
        super(filename, line, column, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "NumberOverflowError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
