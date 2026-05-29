package parser.exceptions;

import source_reader.Position;

public class TupleConstructionError extends ParserError {
    public TupleConstructionError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "TupleConstructionError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
