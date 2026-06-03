package interpeter.exceptions;

import source_reader.Position;

public class InvalidObjectToMethodCallError extends RuntimeError {
    public InvalidObjectToMethodCallError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidObjectToMethodCallError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
