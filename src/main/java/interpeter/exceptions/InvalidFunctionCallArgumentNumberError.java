package interpeter.exceptions;

import source_reader.Position;

public class InvalidFunctionCallArgumentNumberError extends RuntimeError {
    public InvalidFunctionCallArgumentNumberError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidFunctionCallArgumentError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
