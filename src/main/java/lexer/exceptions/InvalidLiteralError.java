package lexer.exceptions;

import source_reader.Position;

public class InvalidLiteralError extends LexicalError {
    public InvalidLiteralError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidLiteralError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
