package parser.exceptions;

import source_reader.Position;

public class DictConstructionError extends ParserError {
    public DictConstructionError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "DictConstructionError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
