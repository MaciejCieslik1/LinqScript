package parser.exceptions;

import source_reader.Position;

public class ListConstructionError extends ParserError {
    public ListConstructionError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "ListConstructionError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
