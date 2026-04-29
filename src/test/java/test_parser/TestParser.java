package test_parser;

import lexer.Lexer;
import lexer.exceptions.LexicalError;
import org.junit.jupiter.api.Test;
import parser.ErrorHandler;
import parser.Parser;
import parser.exceptions.ParserError;
import parser.nodes.ProgramNode;
import source_reader.Position;
import source_reader.SourceReader;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class TestParser {
    private final String FILENAME = "test.ls";
    private final int MAX_IDENTIFIER_LENGTH = 128;
    private final int MAX_STRING_LENGTH = 1024;
    private final int MAX_FRACTION_LENGTH = 6;

    @Test
    public void parseBoolLiteralTrue() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "true";
        SourceReader sr = new SourceReader(FILENAME, new StringReader(input));
        Lexer lexer = new Lexer(sr, FILENAME, MAX_IDENTIFIER_LENGTH, MAX_STRING_LENGTH, MAX_FRACTION_LENGTH);
        ErrorHandler errorHandler = new ErrorHandler();
        Parser parser = new Parser(FILENAME, lexer, errorHandler);

        ProgramNode result = parser.parse();
        Position position = result.getStatements().get(0).getPosition();
        String correct = "true";
        Position correctPosition = new Position(1, 1);
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correct, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
        assertEquals(correctPosition, position);
    }

    @Test
    public void parseBoolLiteralFalse() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "false";
        SourceReader sr = new SourceReader(FILENAME, new StringReader(input));
        Lexer lexer = new Lexer(sr, FILENAME, MAX_IDENTIFIER_LENGTH, MAX_STRING_LENGTH, MAX_FRACTION_LENGTH);
        ErrorHandler errorHandler = new ErrorHandler();
        Parser parser = new Parser(FILENAME, lexer, errorHandler);

        ProgramNode result = parser.parse();
        Position position = result.getStatements().get(0).getPosition();
        String correct = "true";
        Position correctPosition = new Position(1, 1);
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correct, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
        assertEquals(correctPosition, position);
    }
}
