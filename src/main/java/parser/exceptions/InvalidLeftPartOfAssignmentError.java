package parser.exceptions;

import source_reader.Position;

public class InvalidLeftPartOfAssignmentError extends ParserError {
    public InvalidLeftPartOfAssignmentError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidLeftPartOfAssignmentError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
