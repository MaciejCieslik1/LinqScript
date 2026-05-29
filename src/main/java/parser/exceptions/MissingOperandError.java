package parser.exceptions;

import source_reader.Position;

public class MissingOperandError extends ParserError {

    public MissingOperandError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "MissingOperandError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}

