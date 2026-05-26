package interpeter.exceptions;

import source_reader.Position;

public class DivisionByZeroError extends RuntimeError {
    public DivisionByZeroError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidObjectToIndexError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
