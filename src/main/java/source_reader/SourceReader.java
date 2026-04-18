package source_reader;

import lombok.Data;
import source_reader.exceptions.NewLineTypeMismatchError;
import source_reader.exceptions.SingleCarriageReturnError;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.io.Reader;

@Data
public class SourceReader {
    private final String filename;
    private final Reader reader;
    private int line = 1;
    private int column = 1;
    private LineEndingStyle lineEndingStyle = LineEndingStyle.UNKNOWN;
    private boolean lastCharCR = false;

    public SourceChar nextChar() throws IOException, SourceReaderError {
        Position position = new Position(line, column);
        int nextChar = reader.read();

        return checkChar(nextChar, position);
    }

    public SourceChar checkChar(int charToCheck, Position position) throws IOException, SourceReaderError {
        int READER_OFFSET = 1;
        int NEW_COLUMN_VALUE = 1;
        int TAB_OFFSET = 4;
        int END_OF_FILE_VALUE = -1;

        if (charToCheck == '\n') {
            if (lineEndingStyle == LineEndingStyle.WINDOWS && !lastCharCR) {
                throw new NewLineTypeMismatchError(filename, position,
                        "Invalid file structure. Found posix new line symbol after windows's one");
            }

            if (lineEndingStyle == LineEndingStyle.UNKNOWN) {
                lineEndingStyle = LineEndingStyle.POSIX;
            }

            lastCharCR = false;
            line += READER_OFFSET;
            column = NEW_COLUMN_VALUE;
            
            return new SourceChar('\n', position);
        }
        else if (charToCheck == '\r') {
            checkIfAbandonedCarriageReturn(position);

            if (lineEndingStyle == LineEndingStyle.POSIX) {
                throw new NewLineTypeMismatchError(filename, position,
                        "Invalid file structure. Found windows new line symbol after posix's one");
            }

            lineEndingStyle = LineEndingStyle.WINDOWS;
            lastCharCR = true;

            return nextChar();
        }
        else if (charToCheck == '\t') {
            checkIfAbandonedCarriageReturn(position);

            column += TAB_OFFSET;

            return new SourceChar('\t', position);
        }
        else if (charToCheck == -1) {
            checkIfAbandonedCarriageReturn(position);

            return new SourceChar(END_OF_FILE_VALUE, position);
        }
        checkIfAbandonedCarriageReturn(position);

        column += READER_OFFSET;

        return new SourceChar(charToCheck, position);
    }

    private void checkIfAbandonedCarriageReturn(Position position) throws SourceReaderError {
        if (lastCharCR) {
            throw new SingleCarriageReturnError(filename, position,
                    "Invalid file structure. Found abandoned '\\r' char");
        }
    }
}
