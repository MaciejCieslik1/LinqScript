package parser.exceptions;

import source_reader.Position;

public class NotOpenedBracketError extends ParserError {
    public NotOpenedBracketError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "MissingOperandError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
