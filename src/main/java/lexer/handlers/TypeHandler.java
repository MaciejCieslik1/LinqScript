package lexer.handlers;

import lexer.LexerGuard;
import lexer.Token;
import lexer.exceptions.LexicalError;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import source_reader.Position;
import source_reader.SourceChar;
import source_reader.SourceReader;

import java.io.IOException;
import java.util.function.Predicate;

@RequiredArgsConstructor
@Getter
public abstract class TypeHandler {
    protected final String filename;
    protected final LexerGuard guard;
    protected final SourceReader sourceReader;
    protected SourceChar lastChar = null;

    public abstract Token build(int charValue, Position position) throws IOException, LexicalError;
    protected String concat(int charValue, Predicate<Integer> inspectCondition) throws IOException {
        StringBuilder label = new StringBuilder();

        while(inspectCondition.test(charValue)) {
            label.append((char) charValue);
            lastChar = sourceReader.nextChar();
            charValue = lastChar.value();
        }

        return label.toString();
    }
}
