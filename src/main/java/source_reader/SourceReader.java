package source_reader;

import lombok.Data;

import java.io.IOException;
import java.io.Reader;

@Data
public class SourceReader {
    private final Reader reader;
    private int line = 1;
    private int column = 1;

    public SourceChar nextChar() throws IOException {
        Position position = new Position(line, column);
        int nextChar = reader.read();

        return checkChar(nextChar, position);
    }

    public SourceChar checkChar(int charToCheck, Position position) throws IOException {
        int READER_OFFSET = 1;
        int NEW_COLUMN_VALUE = 1;
        int TAB_OFFSET = 4;
        int END_OF_FILE_VALUE = -1;

        if (charToCheck == '\n') {
            line += READER_OFFSET;
            column = NEW_COLUMN_VALUE;
            return new SourceChar('\n', position);
        }
        else if (charToCheck == '\r') {
            return nextChar();
        }
        else if (charToCheck == '\t') {
            column += TAB_OFFSET;
            return new SourceChar('\t', position);
        }
        else if (charToCheck == -1) {
            return new SourceChar(END_OF_FILE_VALUE, position);
        }
        else {
            column += READER_OFFSET;
            return new SourceChar(charToCheck, position);
        }
    }
}
