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

public class NumberHandler extends TypeHandler{
    public NumberHandler(String filename, LexerGuard guard, SourceReader sourceReader) {
        super(filename, guard, sourceReader);
    }

    public Optional<Token> tryBuild(SourceChar currentSourceChar) throws IOException, SourceReaderError,
            LexicalError {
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

    private Token buildLeadingZeroNumber(Position position) throws IOException, SourceReaderError,
            LexicalError {
        int integralPart = 0;

        lastChar = sourceReader.nextChar();
        int charValue =  lastChar.value();

        if (charValue == '.') {
            float number = buildFractionalPart(integralPart, position);
            return new Token(TokenType.T_FLOAT_LIT, number, position);
        }

        guard.checkIfNumberHasZeroBeforeOtherNumber(charValue, position, "int");
        guard.checkIfLastCharIsLetter(charValue, position);

        return new Token(TokenType.T_INT_LIT, integralPart, position);
    }

    private float buildFractionalPart(int integralPart, Position position) throws IOException,
            SourceReaderError, LexicalError {
        int fractionalAsIntegerPart = 0;
        int digitsAfterDot = 0;
        int MULTIPLIER = 10;

        lastChar = sourceReader.nextChar();
        int charValue = lastChar.value();

        guard.checkIfFractionalPartExists(charValue, position);

        while(Character.isDigit(charValue)) {
            digitsAfterDot++;
            guard.checkFractionLength(digitsAfterDot, position);

            fractionalAsIntegerPart = fractionalAsIntegerPart * MULTIPLIER +
                    Character.getNumericValue(charValue);

            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        double fractionalValue = fractionalAsIntegerPart / (Math.pow(10.0, digitsAfterDot));
        double value = integralPart + fractionalValue;

        guard.checkFloatOverflow(value, position);
        guard.checkIfMultipleDots(charValue, position);
        guard.checkIfLastCharIsLetter(charValue, position);

        return (float) value;
    }

    private Token buildNotLeadingZeroNumber(int charValue, Position position) throws IOException,
            SourceReaderError, LexicalError {
        int integralPart = buildIntegralPart(charValue, position);

        if (lastChar.value() == '.') {
            float number = buildFractionalPart(integralPart, position);
            return new Token(TokenType.T_FLOAT_LIT, number, position);
        }

        return new Token(TokenType.T_INT_LIT, integralPart, position);
    }

    private int buildIntegralPart(int charValue, Position position) throws IOException, SourceReaderError,
            LexicalError {
        long integral = Character.getNumericValue(charValue);
        int lastNumber = 0;

        lastChar = sourceReader.nextChar();
        charValue = lastChar.value();

        while(Character.isDigit(charValue)) {
            lastNumber = Character.getNumericValue(charValue);
            guard.checkIntOverflow(integral * 10 + lastNumber, position);
            integral = integral * 10 + lastNumber;

            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        guard.checkIfLastCharIsLetter(charValue, position);

        return (int) integral;
    }
}
