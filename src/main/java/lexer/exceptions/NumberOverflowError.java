package lexer.exceptions;

import source_reader.Position;

public class NumberOverflowError extends LexicalError {
    public NumberOverflowError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "NumberOverflowError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
