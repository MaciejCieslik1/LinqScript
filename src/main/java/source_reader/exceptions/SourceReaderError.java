package source_reader.exceptions;

import lexer.exceptions.LexicalError;
import source_reader.Position;

public abstract class SourceReaderError extends LexicalError {
    public SourceReaderError(String filename, Position position, String communicate) {
        super(filename, position, communicate);
    }
}

