package test_parser;

import lexer.exceptions.LexicalError;
import org.junit.jupiter.api.Test;
import parser.ErrorHandler;
import parser.Parser;
import parser.exceptions.ParserError;
import parser.nodes.literal_nodes.*;
import parser.nodes.ProgramNode;
import source_reader.Position;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;


import static org.junit.jupiter.api.Assertions.*;


public class TestLiteralParser {
    @Test
    public void parseBoolLiteralTrue() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "true";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        boolean correctValue = true;
        Position correctPosition = new Position(1, 1);
        String correctVisualization = "Program[bool(true)]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertInstanceOf(BoolLitNode.class, result.getStatements().get(0));
        assertEquals(correctValue, ((BoolLitNode) result.getStatements().get(0)).isValue());
        assertEquals(correctPosition, result.getStatements().get(0).getPosition());
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseBoolLiteralFalse() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "false";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        boolean correctValue = false;
        Position correctPosition = new Position(1, 1);
        String correctVisualization = "Program[bool(false)]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertInstanceOf(BoolLitNode.class, result.getStatements().get(0));
        assertEquals(correctValue, ((BoolLitNode) result.getStatements().get(0)).isValue());
        assertEquals(correctPosition, result.getStatements().get(0).getPosition());
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseIntLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "523";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        int correctValue = 523;
        Position correctPosition = new Position(1, 1);
        String correctVisualization = "Program[int(523)]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertInstanceOf(IntLitNode.class, result.getStatements().get(0));
        assertEquals(correctValue, ((IntLitNode) result.getStatements().get(0)).getValue());
        assertEquals(correctPosition, result.getStatements().get(0).getPosition());
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseFloatLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "123.12";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        float correctValue = 123.12f;
        Position correctPosition = new Position(1, 1);
        String correctVisualization = "Program[float(123.12)]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertInstanceOf(FloatLitNode.class, result.getStatements().get(0));
        assertEquals(correctValue, ((FloatLitNode) result.getStatements().get(0)).getValue());
        assertEquals(correctPosition, result.getStatements().get(0).getPosition());
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseCharLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "'a'";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        char correctValue = 'a';
        Position correctPosition = new Position(1, 1);
        String correctVisualization = "Program[char(a)]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertInstanceOf(CharLitNode.class, result.getStatements().get(0));
        assertEquals(correctValue, ((CharLitNode) result.getStatements().get(0)).getValue());
        assertEquals(correctPosition, result.getStatements().get(0).getPosition());
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseStringLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "\"test\"";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctValue = "test";
        Position correctPosition = new Position(1, 1);
        String correctVisualization = "Program[String(test)]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertInstanceOf(StringLitNode.class, result.getStatements().get(0));
        assertEquals(correctValue, ((StringLitNode) result.getStatements().get(0)).getValue());
        assertEquals(correctPosition, result.getStatements().get(0).getPosition());
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }
}
