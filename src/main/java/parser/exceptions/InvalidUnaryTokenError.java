package parser.exceptions;

import source_reader.Position;

public class InvalidUnaryTokenError extends ParserError {
    public InvalidUnaryTokenError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidUnaryTokenError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
