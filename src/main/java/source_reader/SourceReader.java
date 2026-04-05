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
        return new SourceChar('1', new Position(1, 1));
    }
}
