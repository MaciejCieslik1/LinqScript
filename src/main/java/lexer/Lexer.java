package lexer;

import lexer.exceptions.*;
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

    public Token nextToken() throws IOException, LexicalError {
        return recognizeToken(getFirstChar());
    }

    private SourceChar getFirstChar() throws IOException {
        SourceChar currentChar = readChar();

        while (Character.isWhitespace(currentChar.value())) {
            currentChar = readChar();
        }

        return currentChar;
    }

    private SourceChar readChar() throws IOException {
        if (lastChar != null) {
            SourceChar currentChar = lastChar;
            lastChar = null;
            return currentChar;
        }
        return sourceReader.nextChar();
    }

    private Token recognizeToken(SourceChar currentChar) throws IOException, LexicalError {
        int charValue = currentChar.value();
        Position position = currentChar.position();

        if (charValue == -1) {
            return new Token(TokenType.T_EOF, -1, position);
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

    private Token buildIdentifierOrKeyword(int charValue, Position position) throws IOException,
            LexicalError {
        String label = concatIdentifierChars(charValue);
        checkIdentifierLength(label, position);

        TokenType keywordType = KeywordsConfig.KEYWORDS.get(label);

        return new Token(keywordType == null ? TokenType.T_IDENTIFIER : keywordType, label, position);
    }

    private String concatIdentifierChars(int charValue) throws IOException {
        StringBuilder label = new StringBuilder();

        while(isValidIdentifierChar(charValue)) {
            label.append((char) charValue);
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        return label.toString();
    }

    private boolean isValidIdentifierChar(int charValue) {
        return Character.isLetter(charValue) || Character.isDigit(charValue) || charValue == '_';
    }

    private void checkIdentifierLength(String label, Position position) throws LexicalError {
        if (label.length() > 128) {
            throw new IdentifierTooLongError(filename, position.line(), position.column(),
                    "Identifier cannot be longer than 128 chars");
        }
    }

    private Token buildNumber(int charValue, Position position) throws IOException, LexicalError {
        if (charValue == '0') {
            return buildLeadingZeroNumber(position);
        }
        return buildNotLeadingZeroNumber(charValue, position);
    }

    private Token buildLeadingZeroNumber(Position position) throws IOException, LexicalError {
        String label = "0";
        String numberType = "int";

        lastChar = sourceReader.nextChar();
        int charValue =  lastChar.value();

        if (charValue == '.') {
            return buildFloat(label, position);
        }

        checkIfNumberHasZeroBeforeOtherNumber(charValue, position, numberType);
        checkIfLastCharIsLetter(charValue, position);

        return new Token(TokenType.T_INT_LIT, label, position);
    }

    private Token buildFloat(String integralPart, Position position) throws IOException, LexicalError {
        StringBuilder label = new StringBuilder(integralPart + ".");
        lastChar = sourceReader.nextChar();
        int charValue = lastChar.value();

        checkIfFractionalPartExists(charValue, position);

        label.append(concatDigits(charValue));

        return validateFloat(label.toString(), position);
    }

    private void checkIfFractionalPartExists(int charValue, Position position) throws LexicalError {
        if (!(Character.isDigit(charValue))) {
            throw new NumberStructureError(filename, position.line(), position.column(),
                    "Missing fractional part of number");
        }
    }

    private String concatDigits(int charValue) throws IOException {
        StringBuilder label = new StringBuilder();

        while (Character.isDigit(charValue)) {
            label.append((char) charValue);
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        return label.toString();
    }

    private Token validateFloat(String label, Position position) throws LexicalError {
        checkIfMultipleDots(lastChar.value(), position);

        return convertToFloat(label, position);
    }

    private void checkIfMultipleDots(int charValue, Position position) throws LexicalError {
        if (charValue == '.') {
            throw new NumberStructureError(filename, position.line(), position.column(),
                    "Multiple dots are forbidden");
        }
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

    private void checkIfNumberHasZeroBeforeOtherNumber(int charValue, Position position, String type) throws
            LexicalError {
        if (Character.isDigit(charValue)) {
            throw new NumberStructureError(filename, position.line(), position.column(),
                    type + " cannot contain leading zero before other number");
        }
    }

    private void checkIfLastCharIsLetter(int charValue, Position position) throws LexicalError {
        if (Character.isLetter(charValue)) {
            throw new NumberStructureError(filename, position.line(), position.column(),
                    "Number cannot contain letters");
        }
    }

    private Token buildNotLeadingZeroNumber(int charValue, Position position) throws IOException,
            LexicalError {
        String label = concatDigits(charValue);

        return handleNumberTypes(label, lastChar.value(), position);
    }

    private Token handleNumberTypes(String label, int charValue, Position position) throws LexicalError,
            IOException {
        if (charValue == '.') {
            return buildFloat(label, position);
        }
        checkIfLastCharIsLetter(charValue, position);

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

    private Token buildString(Position position) throws IOException, LexicalError {
        lastChar = sourceReader.nextChar();
        int charValue = lastChar.value();

        if (charValue == '"') {
            return new Token(TokenType.T_STRING_LIT, "", position);
        }

        String label = concatString(charValue, position);

        checkStringLength(label, position);

        return new Token(TokenType.T_STRING_LIT, label, position);
    }

    private String concatString(int charValue, Position position) throws LexicalError, IOException {
        StringBuilder label = new StringBuilder();

        while(charValue != '"') {
            checkIfEndOfFile(charValue, position);

            char extractedChar = handleBackslashInString(charValue, position);
            label.append(extractedChar);

            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }
        return label.toString();
    }

    private void checkIfEndOfFile(int charValue, Position position) throws LexicalError {
        if (charValue == -1) {
            throw new UnterminatedElementError(filename, position.line(), position.column(),
                    "Missing \" symbol as String ending");
        }
    }

    private char handleBackslashInString(int charValue, Position position) throws IOException, LexicalError {
        if (charValue == '\\') {
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();

            checkIfEndOfFile(charValue, position);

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

    private void checkStringLength(String label, Position position) throws LexicalError {
        if (label.length() > 1024) {
            throw new StringTooLongError(filename, position.line(), position.column(),
                    "String cannot be longer than 1024 chars");
        }
    }

    private Token buildChar(Position position) throws IOException, LexicalError {
        lastChar = sourceReader.nextChar();
        int lastCharValue = lastChar.value();

        lastChar = sourceReader.nextChar();
        int charValue = lastChar.value();

        char label = extractChar(lastCharValue, charValue, position);

        return new Token(TokenType.T_CHAR_LIT, String.valueOf(label), position);
    }

    private char extractChar(int lastCharValue, int charValue, Position position) throws LexicalError {
        if (charValue == '\'') {
            return (char) lastCharValue;
        }
        else if (Character.isWhitespace(charValue)) {
            checkIfCharNotBackslash(lastCharValue, position);
            return '\0';
        }
        checkIfCharNotClosed(charValue, position);

        throw new InvalidLiteralError(filename, position.line(), position.column(),
                "char must have exactly one symbol");
    }

    private void checkIfCharNotBackslash(int charValue, Position position) throws LexicalError {
        if (charValue != '\'') {
            throw new UnterminatedElementError(filename, position.line(), position.column(),
                    "Missing ' symbol as char ending");
        }
    }

    private void checkIfCharNotClosed(int charValue, Position position) throws LexicalError {
        if (Character.isWhitespace(charValue) || charValue == -1) {
            throw new UnterminatedElementError(filename, position.line(), position.column(),
                    "Missing ' symbol as char ending");
        }
    }

    private Token buildSymbol(int charValue, Position position) throws InvalidTokenError, IOException {
        String singleMeaningSymbols = "+-*;:,.()[]{}";
        String advancedSymbols = "/=<>!";

        if (singleMeaningSymbols.contains(String.valueOf((char) charValue))) {
            return buildSingleSymbol(charValue, position);
        }
        else if (advancedSymbols.contains(String.valueOf((char) charValue))) {
            return buildAdvancedSymbol(charValue, position);
        }

        throw new InvalidTokenError(filename, position.line(), position.column(),
                "Unknown symbol");
    }

    private Token buildSingleSymbol(int charValue, Position position) {
        TokenType symbolType = SymbolsConfig.SYMBOLS.get(String.valueOf((char) charValue));

        return new Token(symbolType, String.valueOf((char) charValue), position);
    }

    private Token buildAdvancedSymbol(int charValue, Position position) throws IOException, InvalidTokenError {
        int lastValue = charValue;

        SourceChar currChar = sourceReader.nextChar();
        int currValue = currChar.value();

        if (lastValue == '/') {
            if (currValue == '/') {
                StringBuilder label = new StringBuilder();
                label.append("/");

                while (currValue != '\n') {
                    label.append((char) currValue);

                    currChar = sourceReader.nextChar();
                    currValue = currChar.value();
                }

                return new Token(TokenType.T_COMMENT, label.toString(), position);
            }
            lastChar = currChar;
            return new Token(TokenType.T_DIVISION, "/", position);
        }
        else if (lastValue == '=') {
            if (currValue == '=') {
                currChar = sourceReader.nextChar();
                currValue = currChar.value();

                if (Character.isWhitespace(currValue)) {
                    lastChar = null;
                }
                else {
                    lastChar = currChar;
                }

                return new Token(TokenType.T_EQUAL, "==", position);
            }
            lastChar = currChar;
            return new Token(TokenType.T_ASSIGNMENT, "=", position);
        }
        else if (lastValue == '<') {
            if (currValue == '=') {
                currChar = sourceReader.nextChar();
                currValue = currChar.value();

                if (Character.isWhitespace(currValue)) {
                    lastChar = null;
                }
                else {
                    lastChar = currChar;
                }

                return new Token(TokenType.T_LESS_EQUAL, "<=", position);
            }
            lastChar = currChar;
            return new Token(TokenType.T_LESS, "<", position);
        }

        else if (lastValue == '>') {
            if (currValue == '=') {
                currChar = sourceReader.nextChar();
                currValue = currChar.value();

                if (Character.isWhitespace(currValue)) {
                    lastChar = null;
                }
                else {
                    lastChar = currChar;
                }

                return new Token(TokenType.T_GREATER_EQUAL, ">=", position);
            }
            lastChar = currChar;
            return new Token(TokenType.T_GREATER, ">", position);
        }
        else {
            if (currValue == '=') {
                currChar = sourceReader.nextChar();
                currValue = currChar.value();

                if (Character.isWhitespace(currValue)) {
                    lastChar = null;
                }
                else {
                    lastChar = currChar;
                }

                return new Token(TokenType.T_NOT_EQUAL, "!=", position);
            }

            throw new InvalidTokenError(filename, position.line(), position.column(),
                    "Unknown token");
        }
    }
}
