package parser.exceptions;

import source_reader.Position;

public class InvalidRelationalOperatorError extends ParserError {
    public InvalidRelationalOperatorError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidRelationalOperatorError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
