package lexer;

import source_reader.Position;

public record Token(TokenType type, Object value, Position position) {
}
