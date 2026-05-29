package parser.exceptions;

import source_reader.Position;

public class NoFunctionsInStreamError extends ParserError {
    public NoFunctionsInStreamError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "NoFunctionsInStreamError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
