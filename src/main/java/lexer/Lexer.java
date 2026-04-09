package lexer;

import lexer.exceptions.IdentifierTooLongError;
import lexer.exceptions.NumberOverflowError;
import lexer.exceptions.NumberStructureError;
import lexer.exceptions.StringTooLongError;
import lombok.RequiredArgsConstructor;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;

import java.io.IOException;

@RequiredArgsConstructor
public class Lexer {
    private final SourceReader sourceReader;
    private final String filename;
    private SourceChar lastChar = null;

    public Token nextToken() throws IOException, NumberOverflowError, NumberStructureError, IdentifierTooLongError, StringTooLongError {
        SourceChar currentChar = getFirstChar();

        int charValue = currentChar.value();
        Position position = currentChar.position();

        if (charValue == -1) {
            return new Token(TokenType.T_EOF, -1, currentChar.position());
        }
        else if (Character.isLetter(charValue) || charValue == '_') {
            return buildIdentifierOrKeyword(charValue, position);
        }
        else if (Character.isDigit(charValue)) {
            return buildNumber(charValue, position);
        }
        else if (charValue == '"') {
            return buildString(position);
        }
        else if (charValue == '\'') {
            return buildChar(position);
        }
        else {
            return buildSymbol(charValue, position);
        }
    }

    private SourceChar getFirstChar() throws IOException {
        SourceChar currentChar = readChar();

        while (Character.isWhitespace(currentChar.value())) {
            currentChar = readChar();
        }

        return currentChar;
    }

    private  SourceChar readChar() throws IOException {
        if (lastChar != null) {
            SourceChar currentChar = lastChar;
            lastChar = null;
            return currentChar;
        }
        return sourceReader.nextChar();
    }

    private Token buildIdentifierOrKeyword(int charValue, Position position) throws IOException, IdentifierTooLongError {
        StringBuilder label = new StringBuilder();

        while(Character.isLetter(charValue) || Character.isDigit(charValue) || charValue == '_') {
            label.append((char) charValue);
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        String labelValue = label.toString();

        if (labelValue.length() > 128) {
            throw new IdentifierTooLongError(filename, position.line(), position.column(),
                    "Identifier cannot be longer than 128 chars");
        }

        TokenType keywordType = KeywordsConfig.KEYWORDS.get(labelValue);

        return new Token(keywordType == null ? TokenType.T_IDENTIFIER : keywordType,
                labelValue, position);
    }

    private Token buildNumber(int charValue, Position position) throws IOException,
            NumberStructureError, NumberOverflowError {
        if (charValue == '0') {
            return buildLeadingZeroNumber(position);
        }

        StringBuilder label = new StringBuilder();

        while (Character.isDigit(charValue)) {
            label.append((char) charValue);
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        if (charValue == '.') {
            return buildFloat(label, position);
        }

        try {
            int value = Integer.parseInt(label.toString());
            return new Token(TokenType.T_INT_LIT, value, position);
        }
        catch (Exception e) {
            throw new NumberOverflowError(filename, position.line(), position.column(),
                "int overflow, value of the number is too big");
        }
    }

    private Token buildLeadingZeroNumber(Position position) throws IOException, NumberStructureError, NumberOverflowError {
        StringBuilder label = new StringBuilder();
        label.append(0);

        lastChar = sourceReader.nextChar();
        int charValue = lastChar.value();

        if (charValue == '.') {
            return buildFloat(label, position);
        }
        if (Character.isDigit(charValue)) {
            throw new NumberStructureError(filename, position.line(), position.column(),
    "int cannot contain leading zero before other number");
        }

        int zeroValueLiteral= 0;
        return new Token(TokenType.T_INT_LIT, zeroValueLiteral, position);
    }

    private Token buildFloat(StringBuilder label, Position position) throws IOException,
            NumberStructureError, NumberOverflowError {
        label.append('.');
        lastChar = sourceReader.nextChar();
        int charValue = lastChar.value();

        while (Character.isDigit(charValue)) {
            label.append((char) charValue);
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        if (charValue == '.') {
            throw new NumberStructureError(filename, position.line(), position.column(),
                    "Multiple dots are forbidden");
        }

        try {
            float value = Float.parseFloat(label.toString());
            return new Token(TokenType.T_FLOAT_LIT, value, position);
        }
        catch (Exception e) {
            throw new NumberOverflowError(filename, position.line(), position.column(),
                    "float overflow, value of the number is too big");
        }
    }

    private Token buildString(Position position) throws IOException, StringTooLongError {
        StringBuilder label = new StringBuilder();

        lastChar = sourceReader.nextChar();
        int charValue = lastChar.value();

        if (charValue == '"') {
            return new Token(TokenType.T_STRING_LIT, "", position);
        }

        while(!(charValue == '"')) {
            label.append((char) charValue);
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        String labelValue = label.toString();
        if (labelValue.length() > 1024) {
            throw new StringTooLongError(filename, position.line(), position.column(),
                    "String cannot be longer than 1024 chars");
        }

        return new Token(TokenType.T_STRING_LIT, labelValue, position);
    }
}
