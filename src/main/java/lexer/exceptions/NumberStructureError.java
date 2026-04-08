package lexer.exceptions;

public class NumberStructureError extends LexicalError {
    public NumberStructureError(String filename, int line, int column, String communicate) {
        super(filename, line, column, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "NumberStructureError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
