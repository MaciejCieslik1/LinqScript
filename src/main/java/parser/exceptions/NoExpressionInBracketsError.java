package parser.exceptions;

import source_reader.Position;

public class NoExpressionInBracketsError extends ParserError {
    public NoExpressionInBracketsError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "NoExpressionInBracketsError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
