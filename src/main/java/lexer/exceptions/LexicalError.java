package lexer.exceptions;

import source_reader.Position;

public abstract class LexicalError extends Exception {
    protected final String filename;
    protected final int line;
    protected final int column;
    protected final String communicate;

    public LexicalError(String filename, Position position, String communicate) {
        this.filename = filename;
        this.line = position.line();
        this.column = position.column();
        this.communicate = communicate;
    }

    @Override
    public String getMessage() {
        String message = "line: " + line + " column: " + column + " communicate: " + communicate;
        if (filename != null) {
            message += "filename: " + filename + message;
        }
        return message;
    }
}
