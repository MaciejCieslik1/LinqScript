package interpeter.exceptions;

import source_reader.Position;

public class InvalidAggregateFunctionError extends RuntimeError {
    public InvalidAggregateFunctionError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "InvalidAggregateFunctionError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
