package lexer;

import lexer.exceptions.*;
import source_reader.Position;

public record LexerGuard(String filename) {
    public void checkIdentifierLength(String label, Position position) throws LexicalError {
        if (label.length() > 128) {
            throw new IdentifierTooLongError(filename, position.line(), position.column(),
                    "Identifier cannot be longer than 128 chars");
        }
    }

    public void checkIfFractionalPartExists(int charValue, Position position) throws LexicalError {
        if (!(Character.isDigit(charValue))) {
            throw new NumberStructureError(filename, position.line(), position.column(),
                    "Missing fractional part of number");
        }
    }

    public void checkIfMultipleDots(int charValue, Position position) throws LexicalError {
        if (charValue == '.') {
            throw new NumberStructureError(filename, position.line(), position.column(),
                    "Multiple dots are forbidden");
        }
    }

    public void checkIfNumberHasZeroBeforeOtherNumber(int charValue, Position position, String type) throws
            LexicalError {
        if (Character.isDigit(charValue)) {
            throw new NumberStructureError(filename, position.line(), position.column(),
                    type + " cannot contain leading zero before other number");
        }
    }

    public void checkIfLastCharIsLetter(int charValue, Position position) throws LexicalError {
        if (Character.isLetter(charValue)) {
            throw new NumberStructureError(filename, position.line(), position.column(),
                    "Number cannot contain letters");
        }
    }

    public void checkStringLength(String label, Position position) throws LexicalError {
        if (label.length() > 1024) {
            throw new StringTooLongError(filename, position.line(), position.column(),
                    "String cannot be longer than 1024 chars");
        }
    }

    public void checkIfEndOfFile(int charValue, Position position) throws LexicalError {
        if (charValue == -1) {
            throw new UnterminatedElementError(filename, position.line(), position.column(),
                    "Missing \" symbol as String ending");
        }
    }

    public void checkIfCharNotBackslash(int charValue, Position position) throws LexicalError {
        if (charValue != '\'') {
            throw new UnterminatedElementError(filename, position.line(), position.column(),
                    "Missing ' symbol as char ending");
        }
    }

    public void checkIfCharNotClosed(int charValue, Position position) throws LexicalError {
        if (Character.isWhitespace(charValue) || charValue == -1) {
            throw new UnterminatedElementError(filename, position.line(), position.column(),
                    "Missing ' symbol as char ending");
        }
    }

    public void checkIntOverflow(long value, Position position) throws LexicalError {
        if (value > Integer.MAX_VALUE) {
            throw new NumberOverflowError(filename, position.line(), position.column(),
                    "int overflow, value of the number is too big");
        }
    }

    public void checkFloatOverflow(double value, Position position) throws LexicalError {
        if (value > Float.MAX_VALUE) {
            throw new NumberOverflowError(filename, position.line(), position.column(),
                    "float overflow, value of the number is too big");
        }
    }
}
