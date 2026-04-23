package lexer.exceptions;

import source_reader.Position;

public class UnterminatedElementError extends LexicalError {
    public UnterminatedElementError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "UnterminatedElementError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
