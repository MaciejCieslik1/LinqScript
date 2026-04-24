package lexer;

import lexer.exceptions.*;
import source_reader.Position;

public record LexerGuard(String filename, int maxIdentifierLength, int maxStringLength,
        int maxFractionLength) {
    public void checkIdentifierLength(int length, Position position) throws LexicalError {
        if (length > maxIdentifierLength) {
            throw new IdentifierTooLongError(filename, position, maxIdentifierLength, length);
        }
    }

    public void checkIfFractionalPartExists(int charValue, Position position) throws LexicalError {
        if (!(Character.isDigit(charValue))) {
            throw new NumberStructureError(filename, position,
                    "Missing fractional part of number. Found: " + formatChar(charValue));
        }
    }

    public void checkIfMultipleDots(int charValue, Position position) throws LexicalError {
        if (charValue == '.') {
            throw new NumberStructureError(filename, position,
                    "Multiple dots are forbidden. Found: " + formatChar(charValue));
        }
    }

    public void checkFractionLength(int length, Position position) throws LexicalError {
        if (length > maxFractionLength) {
            throw new FractionTooLongError(filename, position, maxFractionLength, length);
        }
    }

    public void checkIfNumberHasZeroBeforeOtherNumber(int charValue, Position position, String type) throws
            LexicalError {
        if (Character.isDigit(charValue)) {
            throw new NumberStructureError(filename, position, type +
                    " cannot contain leading zero before other number. Found: " + formatChar(charValue));
        }
    }

    public void checkIfLastCharIsLetter(int charValue, Position position) throws LexicalError {
        if (Character.isLetter(charValue)) {
            throw new NumberStructureError(filename, position,
                    "Number cannot contain letters. Found: " + formatChar(charValue));
        }
    }

    public void checkStringLength(int length, Position position) throws LexicalError {
        if (length > maxStringLength) {
            throw new StringTooLongError(filename, position, maxStringLength, length);
        }
    }

    public void checkIfEndOfFile(int charValue, Position position) throws LexicalError {
        if (charValue == GlobalConfig.EOF_VALUE) {
            throw new UnterminatedElementError(filename, position,
                    "Missing \" symbol as String ending. Found: '" + formatChar(charValue) + "'");
        }
    }

    public void checkIfCharNotClosed(int charValue, Position position) throws LexicalError {
        if (Character.isWhitespace(charValue) || charValue == GlobalConfig.EOF_VALUE) {
            throw new UnterminatedElementError(filename, position,
                    "Missing ' symbol as char ending. Found: '" + formatChar(charValue) + "'");
        }
    }

    public void checkIfCharHasMultipleSymbols(int charValue, Position position) throws InvalidLiteralError {
        if (charValue != '\'') {
            throw new InvalidLiteralError(filename, position,
                    "char must have exactly one symbol. Found: '" + (char) charValue + "'");
        }
    }

    public void checkIntOverflow(long value, Position position) throws LexicalError {
        if (value > Integer.MAX_VALUE) {
            throw new NumberOverflowError(filename, position,
                    "int overflow, value of the number is too big. Found: '" + value + "'");
        }
    }

    public void checkFloatOverflow(double value, Position position) throws LexicalError {
        if (value > Float.MAX_VALUE) {
            throw new NumberOverflowError(filename, position,
                    "float overflow, value of the number is too big. Found: '" + value + "'");
        }
    }

    private String formatChar(int charValue) {
        if (charValue == GlobalConfig.EOF_VALUE) {
            return "EOF";
        }
        if (charValue == '\n') {
            return "\\n (new line)";
        }
        if (charValue == '\r') {
            return "\\r (carriage return)";
        }
        if (charValue == '\t') {
            return "\\t (tab)";
        }
        if (Character.isISOControl(charValue)) {
            return "control character, code (" + charValue + ")";
        }
        return "'" + (char) charValue + "'";
    }
}
