package lexer.exceptions;

import source_reader.Position;

public class IdentifierTooLongError extends LexicalError {
    private final int maxLength;
    private final int currentLength;

    public IdentifierTooLongError(String filename, Position position, int maxLength, int currentLength) {
        super(filename, position, null);
        this.maxLength = maxLength;
        this.currentLength = currentLength;
    }

    @Override
    public String getMessage() {
        String errorCategory = "IdentifierTooLongError";
        String message = "[" + errorCategory + "] " + "line: " + line + " column: " + column +
                " communicate: Identifier cannot be longer than " + maxLength + " chars. " + "Current length: "
                + currentLength;
        if (filename != null) {
            message += "filename: " + filename + message;
        }
        return message;
    }
}
