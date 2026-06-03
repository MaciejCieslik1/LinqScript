package lexer.handlers;

import lexer.LexerGuard;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.InvalidLiteralError;
import lexer.exceptions.LexicalError;
import lexer.exceptions.UnknownEscapeSequenceError;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.util.Optional;

public class CharHandler extends TypeHandler {
    public CharHandler(String filename, LexerGuard guard, SourceReader sourceReader) {
        super(filename, guard, sourceReader);
    }

    public Optional<Token> tryBuild(SourceChar currentSourceChar) throws IOException,
            SourceReaderError, LexicalError {
        int charValue = currentSourceChar.value();
        Position position = currentSourceChar.position();

        if (charValue != '\'') {
            return Optional.empty();
        }

        lastChar = sourceReader.nextChar();
        int lastCharValue = lastChar.value();

        lastChar = sourceReader.nextChar();
        charValue = lastChar.value();

        if (lastCharValue == '\'' && charValue != '\'') {
            return Optional.of(new Token(TokenType.T_CHAR_LIT, '\0', position));
        }

        char label = extractChar(lastCharValue, charValue, position);

        lastChar = sourceReader.nextChar();

        return Optional.of(new Token(TokenType.T_CHAR_LIT, label, position));
    }

    private char extractChar(int lastCharValue, int charValue, Position position) throws IOException,
            SourceReaderError, LexicalError {
        if (charValue == '\'') {
            return (char) lastCharValue;
        }
        else if (lastCharValue == '\\') {
            return createEscapeChar(charValue, position);
        }

        guard.checkIfCharNotClosed(charValue, position);

        throw new InvalidLiteralError(filename, position,
                "char must have exactly one symbol. Found: '" + (char) charValue + "'");
    }

    private char createEscapeChar(int charValue, Position position) throws IOException, SourceReaderError,
            LexicalError {
        char escapeChar = CharHandler.createEscapeSequence((char) charValue, filename, position);

        lastChar = sourceReader.nextChar();
        charValue = lastChar.value();

        guard.checkIfCharNotClosed(charValue, position);
        guard.checkIfCharHasMultipleSymbols(charValue, position);

        return escapeChar;
    }

    public static char createEscapeSequence(char symbol, String filename, Position position) throws
            LexicalError {
        return switch (symbol) {
            case 'n' -> '\n';
            case 't' -> '\t';
            case 'r' -> '\r';
            case '\'' -> '\'';
            case '\"' -> '\"';
            case '\\' -> '\\';
            default -> throw new UnknownEscapeSequenceError(filename, position,
                    "Unknown escape sequence. Found: '\\" + symbol + "'");
        };
    }
}
