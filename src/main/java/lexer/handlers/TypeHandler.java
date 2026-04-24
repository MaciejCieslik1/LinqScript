package lexer.handlers;

import lexer.LexerGuard;
import lexer.Token;
import lexer.exceptions.LexicalError;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import source_reader.SourceChar;
import source_reader.SourceReader;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.util.Optional;

@RequiredArgsConstructor
@Getter
public abstract class TypeHandler {
    protected final String filename;
    protected final LexerGuard guard;
    protected final SourceReader sourceReader;
    protected SourceChar lastChar = null;

    public abstract Optional<Token> tryBuild(SourceChar currentSourceChar) throws IOException, LexicalError, SourceReaderError;
}
