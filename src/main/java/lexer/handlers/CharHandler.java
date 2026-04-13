package lexer.handlers;

import lexer.LexerGuard;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.InvalidLiteralError;
import lexer.exceptions.LexicalError;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;

import java.io.IOException;
import java.util.Optional;

public class CharHandler extends TypeHandler {
    public CharHandler(String filename, LexerGuard guard, SourceReader sourceReader) {
        super(filename, guard, sourceReader);
    }

    public Optional<Token> tryBuild(SourceChar currentSourceChar) throws IOException, LexicalError {
        int charValue = currentSourceChar.value();
        Position position = currentSourceChar.position();

        if (charValue != '\'') {
            return Optional.empty();
        }

        lastChar = sourceReader.nextChar();
        int lastCharValue = lastChar.value();

        lastChar = sourceReader.nextChar();
        charValue = lastChar.value();

        char label = extractChar(lastCharValue, charValue, position);

        lastChar = sourceReader.nextChar();

        return Optional.of(new Token(TokenType.T_CHAR_LIT, String.valueOf(label), position));
    }

    private char extractChar(int lastCharValue, int charValue, Position position) throws LexicalError {
        if (charValue == '\'') {
            return (char) lastCharValue;
        }
        else if (Character.isWhitespace(charValue)) {
            guard.checkIfCharNotBackslash(lastCharValue, position);
            return '\0';
        }
        guard.checkIfCharNotClosed(charValue, position);

        throw new InvalidLiteralError(filename, position.line(), position.column(),
                "char must have exactly one symbol");
    }
}
