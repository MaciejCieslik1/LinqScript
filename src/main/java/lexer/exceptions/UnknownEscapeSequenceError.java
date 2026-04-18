package lexer.exceptions;

import source_reader.Position;

public class UnknownEscapeSequenceError extends LexicalError {
    public UnknownEscapeSequenceError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "UnknownEscapeSequenceError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
