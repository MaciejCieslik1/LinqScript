package parser.exceptions;

import source_reader.Position;

public class CollectionConstructionError extends ParserError {
    public CollectionConstructionError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "CollectionConstructionError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
