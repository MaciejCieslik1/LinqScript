package lexer.handlers;

import lexer.LexerGuard;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.LexicalError;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.util.Optional;

public class StringHandler extends TypeHandler {
    public StringHandler(String filename, LexerGuard guard, SourceReader sourceReader) {
        super(filename, guard, sourceReader);
    }

    public Optional<Token> tryBuild(SourceChar currentSourceChar) throws IOException, SourceReaderError,
            LexicalError {
        int charValue = currentSourceChar.value();
        Position position = currentSourceChar.position();

        if (charValue != '"') {
            return Optional.empty();
        }

        lastChar = sourceReader.nextChar();
        charValue = lastChar.value();

        String label = concatString(charValue, position);

        return Optional.of(new Token(TokenType.T_STRING_LIT, label, position));
    }

    private String concatString(int charValue, Position position) throws IOException, SourceReaderError,
            LexicalError {
        StringBuilder label = new StringBuilder();

        while(charValue != '"') {
            guard.checkIfEndOfFile(charValue, position);
            guard.checkStringLength(label.length() + 1, position);

            char extractedChar = handleBackslashInString(charValue, position);
            label.append(extractedChar);

            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        lastChar = sourceReader.nextChar();
        return label.toString();
    }

    private char handleBackslashInString(int charValue, Position position) throws IOException,
            SourceReaderError, LexicalError {
        if (charValue == '\\') {
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();

            guard.checkIfEndOfFile(charValue, position);

            charValue = CharHandler.createEscapeSequence((char) charValue, filename, position);
        }
        return (char) charValue;
    }
}
