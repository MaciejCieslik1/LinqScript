package lexer.handlers;

import lexer.LexerGuard;
import lexer.SymbolsConfig;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.InvalidTokenError;
import lexer.exceptions.LexicalError;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.util.Optional;

public class SymbolHandler extends TypeHandler {
    public SymbolHandler(String filename, LexerGuard guard, SourceReader sourceReader) {
        super(filename, guard, sourceReader);
    }

    public Optional<Token> tryBuild(SourceChar currentSourceChar) throws IOException, SourceReaderError,
            LexicalError{
        int charValue = currentSourceChar.value();
        Position position = currentSourceChar.position();

        final String SINGLE_MEANING_SYMBOLS = "+-*;:,.()[]{}";
        final String ADVANCED_MEANING_SYMBOLS = "/=<>!";

        if (SINGLE_MEANING_SYMBOLS.contains(String.valueOf((char) charValue))) {
            return Optional.of(buildSingleSymbol(charValue, position));
        }
        else if (ADVANCED_MEANING_SYMBOLS.contains(String.valueOf((char) charValue))) {
            return Optional.of(buildAdvancedSymbol(charValue, position));
        }

        return Optional.empty();
    }

    private Token buildSingleSymbol(int charValue, Position position) {
        TokenType symbolType = SymbolsConfig.SYMBOLS.get(String.valueOf((char) charValue));

        return new Token(symbolType, String.valueOf((char) charValue), position);
    }

    private Token buildAdvancedSymbol(int charValue, Position position) throws IOException, SourceReaderError,
            LexicalError {
        SourceChar currChar = sourceReader.nextChar();

        if (charValue == '/') {
            return findCommentOrDivisionSymbol(currChar, position);
        }
        else if (charValue == '!') {
            return findNotEqualSymbol(currChar, position);
        }
        return findRelationalSymbol(charValue, currChar, position);
    }

    private Token findCommentOrDivisionSymbol(SourceChar currChar, Position position) throws
            IOException, SourceReaderError {
        int currValue = currChar.value();

        if (currValue == '/') {
            String label = concatComment();

            return new Token(TokenType.T_COMMENT, label, position);
        }

        lastChar = currChar;
        return new Token(TokenType.T_DIVISION, "/", position);
    }

    private String concatComment() throws IOException, SourceReaderError {
        StringBuilder label = new StringBuilder();

        lastChar = sourceReader.nextChar();
        int charValue = lastChar.value();

        while(charValue != '\n') {
            label.append((char) charValue);
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        return label.toString();
    }

    private Token findNotEqualSymbol(SourceChar currChar, Position position) throws IOException,
            SourceReaderError, LexicalError {
        if (currChar.value() == '=') {
            setLastChar();
            return new Token(TokenType.T_NOT_EQUAL, "!=", position);
        }

        throw new InvalidTokenError(filename, position, "Unknown token. Found: '" +
                currChar.value() + "'");
    }

    private Token findRelationalSymbol(int charValue, SourceChar currChar, Position position) throws
            IOException, SourceReaderError {
        String tokenId = createTokenId(charValue, currChar);
        TokenType symbolType = SymbolsConfig.SYMBOLS.get(tokenId);

        return new Token(symbolType, tokenId, position);
    }

    private String createTokenId(int charValue, SourceChar currChar) throws IOException, SourceReaderError {
        if (currChar.value() == '=') {
            setLastChar();
            return (char) charValue + "=";
        }

        lastChar = currChar;
        return String.valueOf((char) charValue);
    }

    private void setLastChar() throws IOException, SourceReaderError {
        SourceChar currChar = sourceReader.nextChar();
        int currValue = currChar.value();

        if (Character.isWhitespace(currValue)) {
            lastChar = null;
        }
        else {
            lastChar = currChar;
        }
    }
}
