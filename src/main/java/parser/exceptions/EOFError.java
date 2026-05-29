package parser.exceptions;

import source_reader.Position;

public class EOFError extends ParserError {
    public EOFError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "EOFError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
