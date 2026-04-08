package lexer;

import lombok.Data;
import source_reader.Position;
import source_reader.SourceReader;

import java.io.IOException;

@Data
public class Lexer {
    private final SourceReader sourceReader;
    private final String filename;

    public Token nextToken() throws IOException {
        return new Token(TokenType.T_EOF, null, new Position(1, 1));
    }
}
