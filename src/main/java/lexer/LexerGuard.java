package lexer;

import lexer.exceptions.*;
import source_reader.Position;

public record LexerGuard(String filename) {
    public void checkIdentifierLength(String label, Position position) throws LexicalError {
        if (label.length() > GlobalConfig.MAX_IDENTIFIER_LENGTH) {
            throw new IdentifierTooLongError(filename, position,
                    "Identifier cannot be longer than " + GlobalConfig.MAX_IDENTIFIER_LENGTH +
                            " chars. Found: " + label);
        }
    }

    public void checkIfFractionalPartExists(int charValue, Position position) throws LexicalError {
        if (!(Character.isDigit(charValue))) {
            throw new NumberStructureError(filename, position,
                    "Missing fractional part of number. Found: " + (char) charValue);
        }
    }

    public void checkIfMultipleDots(int charValue, Position position) throws LexicalError {
        if (charValue == '.') {
            throw new NumberStructureError(filename, position,
                    "Multiple dots are forbidden. Found: " + (char) charValue);
        }
    }

    public void checkIfNumberHasZeroBeforeOtherNumber(int charValue, Position position, String type) throws
            LexicalError {
        if (Character.isDigit(charValue)) {
            throw new NumberStructureError(filename, position, type +
                            " cannot contain leading zero before other number. Found: " + (char) charValue);
        }
    }

    public void checkIfLastCharIsLetter(int charValue, Position position) throws LexicalError {
        if (Character.isLetter(charValue)) {
            throw new NumberStructureError(filename, position,
                    "Number cannot contain letters. Found: " + (char) charValue);
        }
    }

    public void checkStringLength(String label, Position position) throws LexicalError {
        if (label.length() > GlobalConfig.MAX_STRING_LENGTH) {
            throw new StringTooLongError(filename, position,
                    "String cannot be longer than " + GlobalConfig.MAX_STRING_LENGTH
                            + " chars. Found: " + label);
        }
    }

    public void checkIfEndOfFile(int charValue, Position position) throws LexicalError {
        if (charValue == GlobalConfig.EOF_VALUE) {
            throw new UnterminatedElementError(filename, position,
                    "Missing \" symbol as String ending. Found: " + (char) charValue);
        }
    }

    public void checkIfCharNotBackslash(int charValue, Position position) throws LexicalError {
        if (charValue != '\'') {
            throw new UnterminatedElementError(filename, position,
                    "Missing ' symbol as char ending. Found: " + (char) charValue);
        }
    }

    public void checkIfCharNotClosed(int charValue, Position position) throws LexicalError {
        if (Character.isWhitespace(charValue) || charValue == GlobalConfig.EOF_VALUE) {
            throw new UnterminatedElementError(filename, position,
                    "Missing ' symbol as char ending. Found: " + (char) charValue);
        }
    }

    public void checkIntOverflow(long value, Position position) throws LexicalError {
        if (value > Integer.MAX_VALUE) {
            throw new NumberOverflowError(filename, position,
                    "int overflow, value of the number is too big. Found: " + value);
        }
    }

    public void checkFloatOverflow(double value, Position position) throws LexicalError {
        if (value > Float.MAX_VALUE) {
            throw new NumberOverflowError(filename, position,
                    "float overflow, value of the number is too big. Found: " + value);
        }
    }
}
