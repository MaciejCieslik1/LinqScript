package lexer.handlers;

import lexer.KeywordsConfig;
import lexer.LexerGuard;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.LexicalError;
import source_reader.Position;
import source_reader.SourceReader;

import java.io.IOException;

public class IdentifierHandler extends TypeHandler {
    public IdentifierHandler(String filename, LexerGuard guard, SourceReader sourceReader) {
        super(filename, guard, sourceReader);
    }

    public Token build(int charValue, Position position) throws IOException, LexicalError {
        String label = super.concat(charValue, this::isValidIdentifierConcatCheck);
        guard.checkIdentifierLength(label, position);

        TokenType keywordType = KeywordsConfig.KEYWORDS.get(label);

        return new Token(keywordType == null ? TokenType.T_IDENTIFIER : keywordType, label, position);
    }

    private boolean isValidIdentifierConcatCheck(int charValue) {
        return Character.isLetter(charValue) || Character.isDigit(charValue) || charValue == '_';
    }
}
