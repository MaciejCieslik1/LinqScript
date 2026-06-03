package interpeter.exceptions;

import source_reader.Position;

public class RuntimeSymbolTableError extends RuntimeError {
    public RuntimeSymbolTableError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }

    @Override
    public String getMessage() {
        String errorCategory = "RuntimeSymbolTableError";
        return "[" + errorCategory + "] " + super.getMessage();
    }
}
