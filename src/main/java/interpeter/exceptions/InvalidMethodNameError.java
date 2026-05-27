package interpeter.exceptions;

import source_reader.Position;

public class InvalidMethodNameError extends RuntimeError {
    public InvalidMethodNameError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidMethodNameError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
