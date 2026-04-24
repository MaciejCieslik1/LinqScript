package lexer.exceptions;

import source_reader.Position;

public class FractionTooLongError extends LexicalError {
    private final int maxLength;
    private final int currentLength;

    public FractionTooLongError(String filename, Position position, int maxLength, int currentLength) {
        super(filename, position, null);
        this.maxLength = maxLength;
        this.currentLength = currentLength;
    }

    @Override
    public String getMessage() {
        String errorCategory = "FractionTooLongError";
        String message = "[" + errorCategory + "] " + "line: " + line + " column: " + column +
                " communicate: Fraction cannot be longer than " + maxLength + " digits. " + "Current length: " +
                currentLength;
        if (filename != null) {
            message += "filename: " + filename + message;
        }
        return message;
    }
}
