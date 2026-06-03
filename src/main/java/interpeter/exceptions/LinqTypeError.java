package interpeter.exceptions;

import source_reader.Position;

public class LinqTypeError extends RuntimeError {
    public LinqTypeError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "LinqTypeError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
