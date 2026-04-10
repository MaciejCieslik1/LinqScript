package lexer.handlers;

import lexer.LexerGuard;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.LexicalError;
import source_reader.Position;
import source_reader.SourceReader;

import java.io.IOException;

public class StringHandler extends TypeHandler {
    public StringHandler(String filename, LexerGuard guard, SourceReader sourceReader) {
        super(filename, guard, sourceReader);
    }

    public Token build(int charValue, Position position) throws IOException, LexicalError {
        lastChar = sourceReader.nextChar();
        charValue = lastChar.value();

        if (charValue == '"') {
            return new Token(TokenType.T_STRING_LIT, "", position);
        }

        String label = concatString(charValue, position);

        guard.checkStringLength(label, position);

        return new Token(TokenType.T_STRING_LIT, label, position);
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
