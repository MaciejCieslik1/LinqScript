package lexer.exceptions;

import source_reader.Position;

public class IdentifierTooLongError extends LexicalError {
    public IdentifierTooLongError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "IdentifierTooLongError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
