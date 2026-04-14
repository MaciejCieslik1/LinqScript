package lexer.exceptions;

import source_reader.Position;

public class StringTooLongError extends LexicalError {
    public StringTooLongError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "StringTooLongError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
