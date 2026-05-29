package parser.exceptions;
import source_reader.Position;

public class UnexpectedTokenError extends ParserError {
    public UnexpectedTokenError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "UnexpectedTokenError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
