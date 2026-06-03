package lexer.exceptions;

import source_reader.Position;

public class StringTooLongError extends LexicalError {
    private final int maxLength;
    private final int currentLength;

    public StringTooLongError(String filename, Position position, int maxLength, int currentLength) {
        super(filename, position, null);
        this.maxLength = maxLength;
        this.currentLength = currentLength;
    }

    @Override
    public String getMessage() {
        String errorCategory = "StringTooLongError";
        String message = "[" + errorCategory + "] communicate: String cannot be longer than " + maxLength +
                " chars. " + "Current length: " +  currentLength + " line: " + line + " column: " + column;
        if (filename != null) {
            message += " filename: " + filename;
        }
        return message;
    }
}
