package parser.exceptions;

import source_reader.Position;

public class NotClosedBracketError extends ParserError {
    public NotClosedBracketError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "NotClosedBracketError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
