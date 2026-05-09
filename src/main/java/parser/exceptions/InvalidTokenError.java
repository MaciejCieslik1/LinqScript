package parser.exceptions;

import source_reader.Position;

public class InvalidTokenError extends ParserError{
    public InvalidTokenError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidTokenError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
