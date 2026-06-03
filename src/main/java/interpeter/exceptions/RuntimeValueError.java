package interpeter.exceptions;

import source_reader.Position;

public class RuntimeValueError extends RuntimeError {
    public RuntimeValueError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "RuntimeValueError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
