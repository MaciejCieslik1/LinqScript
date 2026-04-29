package parser;

import lexer.Lexer;
import lexer.Token;
import lexer.exceptions.LexicalError;
import lombok.Getter;
import parser.exceptions.ParserError;
import parser.nodes.ProgramNode;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.util.ArrayList;

@Getter
public class Parser {
    private final String filename;
    private final Lexer lexer;
    private final ErrorHandler errorHandler;
    private Token lastToken;


    public Parser(String filename, Lexer lexer, ErrorHandler errorHandler) throws IOException,
            SourceReaderError, LexicalError {
        this.filename = filename;
        this.lexer = lexer;
        this.errorHandler = errorHandler;
        this.lastToken = lexer.nextToken();
    }

    public ProgramNode parse() throws IOException, SourceReaderError, LexicalError, ParserError {
        return new ProgramNode(new ArrayList<>());
    }
}
