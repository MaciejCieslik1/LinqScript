package lexer.exceptions;

import source_reader.Position;

public class NumberStructureError extends LexicalError {
    public NumberStructureError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "NumberStructureError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
