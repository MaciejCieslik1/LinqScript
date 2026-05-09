package parser.exceptions;

import source_reader.Position;

public class NotConditionError extends ParserError {
    public NotConditionError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "NotConditionError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
