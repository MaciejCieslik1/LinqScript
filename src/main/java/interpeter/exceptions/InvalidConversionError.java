package interpeter.exceptions;

import source_reader.Position;

public class InvalidConversionError extends RuntimeError {
    public InvalidConversionError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidConversionError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
