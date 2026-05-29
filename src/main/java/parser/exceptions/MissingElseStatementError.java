package parser.exceptions;

import source_reader.Position;

public class MissingElseStatementError extends ParserError {
    public MissingElseStatementError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "MissingElseStatementError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
