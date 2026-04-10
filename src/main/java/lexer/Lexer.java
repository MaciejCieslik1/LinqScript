package lexer;

import lexer.exceptions.*;
import lexer.handlers.*;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;

import java.io.IOException;

public class Lexer {
    private final SourceReader sourceReader;
    private SourceChar lastChar;

    private final IdentifierHandler identifierHandler;
    private final NumberHandler numberHandler;
    private final StringHandler stringHandler;
    private final CharHandler charHandler;
    private final SymbolHandler symbolHandler;

    public Lexer(SourceReader sourceReader, String filename) {
        this.sourceReader = sourceReader;
        this.lastChar = null;
        LexerGuard guard = new LexerGuard(filename);

        this.identifierHandler = new IdentifierHandler(filename, guard, sourceReader);
        this.numberHandler = new NumberHandler(filename, guard, sourceReader);
        this.stringHandler = new StringHandler(filename, guard, sourceReader);
        this.charHandler = new CharHandler(filename, guard, sourceReader);
        this.symbolHandler = new SymbolHandler(filename, guard, sourceReader);
    }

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
            Token token = identifierHandler.build(charValue, position);
            lastChar = identifierHandler.getLastChar();
            return token;
        }
        else if (Character.isDigit(charValue)) {
            Token token = numberHandler.build(charValue, position);
            lastChar = numberHandler.getLastChar();
            return token;
        }
        else if (charValue == '"') {
            return stringHandler.build(charValue, position);
        }
        else if (charValue == '\'') {
            return charHandler.build(charValue, position);
        }
        else {
            Token token = symbolHandler.build(charValue, position);
            lastChar = symbolHandler.getLastChar();
            return token;
        }
    }
}
