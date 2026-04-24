package lexer;

import lexer.exceptions.*;
import lexer.handlers.*;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

public class Lexer {
    private final SourceReader sourceReader;
    private final String filename;
    private SourceChar lastChar;

    private final List<TypeHandler> handlers;

    public Lexer(SourceReader sourceReader, String filename, int maxIdentifierLength, int maxStringLength,
                 int maxFractionLength) {
        this.sourceReader = sourceReader;
        this.filename = filename;
        this.lastChar = null;
        LexerGuard guard = new LexerGuard(filename, maxIdentifierLength, maxStringLength, maxFractionLength);

        this.handlers = List.of(new IdentifierHandler(filename, guard, sourceReader),
                                new NumberHandler(filename, guard, sourceReader),
                                new StringHandler(filename, guard, sourceReader),
                                new CharHandler(filename, guard, sourceReader),
                                new SymbolHandler(filename, guard, sourceReader));
    }

    public Token nextToken() throws IOException, SourceReaderError, LexicalError {
        return recognizeToken(getFirstChar());
    }

    private SourceChar getFirstChar() throws IOException, SourceReaderError {
        SourceChar currentChar = readChar();

        while (Character.isWhitespace(currentChar.value())) {
            currentChar = readChar();
        }

        return currentChar;
    }

    private SourceChar readChar() throws IOException, SourceReaderError {
        if (lastChar != null) {
            SourceChar currentChar = lastChar;
            lastChar = null;
            return currentChar;
        }
        return sourceReader.nextChar();
    }

    private Token recognizeToken(SourceChar currentChar) throws IOException, SourceReaderError, LexicalError  {
        int charValue = currentChar.value();
        Position position = currentChar.position();

        if (charValue == -1) {
            return new Token(TokenType.T_EOF, -1, position);
        }

        for (TypeHandler handler : handlers) {
            Optional<Token> tokenOpt = handler.tryBuild(currentChar);
            if (tokenOpt.isPresent()) {
                lastChar = handler.getLastChar();
                return tokenOpt.get();
            }
        }

        throw new InvalidLiteralError(filename, position, "Invalid symbol. Found: '" +
                (char) charValue + "'");
    }
}
