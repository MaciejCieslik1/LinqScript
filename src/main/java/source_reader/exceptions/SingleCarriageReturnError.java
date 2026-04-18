package source_reader.exceptions;

import source_reader.Position;

public class SingleCarriageReturnError extends SourceReaderError {
    public SingleCarriageReturnError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "SingleCarriageReturnError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
