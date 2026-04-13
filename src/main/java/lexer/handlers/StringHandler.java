package lexer.handlers;

import lexer.LexerGuard;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.LexicalError;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;

import java.io.IOException;
import java.util.Optional;

public class StringHandler extends TypeHandler {
    public StringHandler(String filename, LexerGuard guard, SourceReader sourceReader) {
        super(filename, guard, sourceReader);
    }

    public Optional<Token> tryBuild(SourceChar currentSourceChar) throws IOException, LexicalError {
        int charValue = currentSourceChar.value();
        Position position = currentSourceChar.position();

        if (charValue != '"') {
            return Optional.empty();
        }

        lastChar = sourceReader.nextChar();
        charValue = lastChar.value();

        String label = concatString(charValue, position);

        guard.checkStringLength(label, position);

        return Optional.of(new Token(TokenType.T_STRING_LIT, label, position));
    }

    private String concatString(int charValue, Position position) throws LexicalError, IOException {
        StringBuilder label = new StringBuilder();

        while(charValue != '"') {
            guard.checkIfEndOfFile(charValue, position);

            char extractedChar = handleBackslashInString(charValue, position);
            label.append(extractedChar);

            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        lastChar = sourceReader.nextChar();
        return label.toString();
    }

    private char handleBackslashInString(int charValue, Position position) throws IOException, LexicalError {
        if (charValue == '\\') {
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();

            guard.checkIfEndOfFile(charValue, position);

            charValue = findCharValueToAdd(charValue);
        }
        return (char) charValue;
    }

    private int findCharValueToAdd(int charValue) {
        if (charValue == 'n') {
            return '\n';
        }
        else if (charValue == 't') {
            return '\t';
        }
        return charValue;
    }
}
