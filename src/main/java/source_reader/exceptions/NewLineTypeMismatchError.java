package source_reader.exceptions;

import source_reader.Position;

public class NewLineTypeMismatchError extends SourceReaderError {
    public NewLineTypeMismatchError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "NewLineTypeMismatchError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
