package parser.exceptions;

import source_reader.Position;

public class MissingSemicolonError extends ParserError {
    public MissingSemicolonError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "MissingSemicolonError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
