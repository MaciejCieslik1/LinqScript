package parser.exceptions;

import source_reader.Position;

public class NotTypeError extends ParserError {
    public NotTypeError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "NotTypeError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
