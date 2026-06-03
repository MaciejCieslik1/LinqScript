package interpeter.exceptions;

import source_reader.Position;

public abstract class RuntimeError extends LinqScriptError {
    protected final String filename;
    protected final int line;
    protected final int column;
    protected final String communicate;

    public RuntimeError(String filename, Position position, String communicate) {
        super(communicate);
        this.filename = filename;
        this.line = position.line();
        this.column = position.column();
        this.communicate = communicate;
    }

    @Override
    public String getMessage() {
        String message = "communicate: " + communicate + " line: " + line + " column: " + column;
        if (filename != null) {
            message += " filename: " + filename;
        }
        return message;
    }
}
