package lexer.handlers;

import lexer.LexerGuard;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.LexicalError;
import lexer.exceptions.NumberOverflowError;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;

import java.io.IOException;
import java.util.Optional;

public class NumberHandler extends TypeHandler{
    public NumberHandler(String filename, LexerGuard guard, SourceReader sourceReader) {
        super(filename, guard, sourceReader);
    }

    public Optional<Token> tryBuild(SourceChar currentSourceChar) throws IOException, LexicalError {
        int charValue = currentSourceChar.value();
        Position position = currentSourceChar.position();

        if (!Character.isDigit(charValue)) {
            return Optional.empty();
        }
        else if (charValue == '0') {
            return Optional.of(buildLeadingZeroNumber(position));
        }
        return Optional.of(buildNotLeadingZeroNumber(charValue, position));
    }

    private Token buildLeadingZeroNumber(Position position) throws IOException, LexicalError {
        String label = "0";
        String numberType = "int";

        lastChar = sourceReader.nextChar();
        int charValue =  lastChar.value();

        if (charValue == '.') {
            return buildFloat(label, position);
        }

        guard.checkIfNumberHasZeroBeforeOtherNumber(charValue, position, numberType);
        guard.checkIfLastCharIsLetter(charValue, position);

        return new Token(TokenType.T_INT_LIT, label, position);
    }

    private Token buildFloat(String integralPart, Position position) throws IOException, LexicalError {
        StringBuilder label = new StringBuilder(integralPart + ".");
        lastChar = sourceReader.nextChar();
        int charValue = lastChar.value();

        guard.checkIfFractionalPartExists(charValue, position);

        label.append(concat(charValue));

        return validateFloat(label.toString(), position);
    }

    private String concat(int charValue) throws IOException {
        StringBuilder label = new StringBuilder();

        label.append((char) charValue);
        lastChar = sourceReader.nextChar();
        charValue = lastChar.value();

        while(Character.isDigit(charValue)) {

            label.append((char) charValue);
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        return label.toString();
    }

    private Token validateFloat(String label, Position position) throws LexicalError {
        guard.checkIfMultipleDots(lastChar.value(), position);

        return convertToFloat(label, position);
    }

    private Token convertToFloat(String label, Position position) throws LexicalError {
        try {
            Float.parseFloat(label);
            return new Token(TokenType.T_FLOAT_LIT, label, position);
        }
        catch (Exception e) {
            throw new NumberOverflowError(filename, position.line(), position.column(),
                    "float overflow, value of the number is too big");
        }
    }

    private Token buildNotLeadingZeroNumber(int charValue, Position position) throws IOException,
            LexicalError {
        String label = concat(charValue);

        return handleNumberTypes(label, lastChar.value(), position);
    }

    private Token handleNumberTypes(String label, int charValue, Position position) throws LexicalError,
            IOException {
        if (charValue == '.') {
            return buildFloat(label, position);
        }
        guard.checkIfLastCharIsLetter(charValue, position);

        return validateInt(label, position);
    }

    private Token validateInt(String label, Position position) throws LexicalError {
        try {
            Integer.parseInt(label);
            return new Token(TokenType.T_INT_LIT, label, position);
        }
        catch (Exception e) {
            throw new NumberOverflowError(filename, position.line(), position.column(),
                    "int overflow, value of the number is too big");
        }
    }
}
