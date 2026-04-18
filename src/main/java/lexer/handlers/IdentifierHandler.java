package lexer.handlers;

import lexer.KeywordsConfig;
import lexer.LexerGuard;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.LexicalError;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;

import java.io.IOException;
import java.util.Optional;

public class IdentifierHandler extends TypeHandler {
    public IdentifierHandler(String filename, LexerGuard guard, SourceReader sourceReader) {
        super(filename, guard, sourceReader);
    }

    public Optional<Token> tryBuild(SourceChar currentSourceChar) throws IOException, LexicalError {
        int charValue = currentSourceChar.value();
        Position position = currentSourceChar.position();

        if (!(Character.isLetter(charValue) || charValue == '_')) {
            return Optional.empty();
        }

        String label = concat(charValue);
        guard.checkIdentifierLength(label, position);

        TokenType keywordType = KeywordsConfig.KEYWORDS.get(label);

        return Optional.of(new Token(keywordType == null ? TokenType.T_IDENTIFIER : keywordType, label, position));
    }

    private String concat(int charValue) throws IOException, LexicalError {
        StringBuilder label = new StringBuilder();

        label.append((char) charValue);
        lastChar = sourceReader.nextChar();
        charValue = lastChar.value();

        while(Character.isLetter(charValue) || Character.isDigit(charValue) || charValue == '_') {
            label.append((char) charValue);
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }
        return label.toString();
    }
}
