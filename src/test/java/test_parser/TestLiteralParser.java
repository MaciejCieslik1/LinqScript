package test_parser;

import lexer.exceptions.LexicalError;
import org.junit.jupiter.api.Test;
import parser.ErrorHandler;
import parser.Parser;
import parser.exceptions.ParserError;
import parser.nodes.literal_nodes.*;
import parser.nodes.ProgramNode;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;


import static org.junit.jupiter.api.Assertions.*;


public class TestLiteralParser {
    @Test
    public void parseBoolLiteralTrue() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "func bool main() {return true;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(bool), Identifier(main), Parameters(), " +
            "Block(Return(Type(bool), Value(true))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseBoolLiteralFalse() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "func bool main() {return false;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(bool), Identifier(main), Parameters(), " +
                "Block(Return(Type(bool), Value(false))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseIntLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "func int main() {return 523;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(523))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseFloatLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "func float main() {return 123.13;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(float), Identifier(main), Parameters(), " +
                "Block(Return(Type(float), Value(123.13))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseCharLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "func char main() {return 'a';}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(char), Identifier(main), Parameters(), " +
                "Block(Return(Type(char), Value('a'))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseFuncidLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "func funcid main() {funcid name = \"test\"; return name;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(funcid), Identifier(main), Parameters(), " +
                "Block(Declaration(Type(funcid), Identifier(name), funcid(\"test\")), Return(Type(funcid), " +
                "Identifier(name))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseStringLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "func String main() {return \"Test\";}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(String), Identifier(main), Parameters(), " +
                "Block(Return(Type(String), Value(\"Test\"))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseComplexDictLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "func Dict<String, int> main() {Dict<String, int> grades = " +
            "{\"Bob\": 4, \"Sue\": 3}; return grades;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(Dict<String, int>), Identifier(main), Parameters(), " +
                "Block(Declaration(Type(Dict<String, int>), Identifier(grades), " +
                "Pairs({\"Bob\", 4}, {\"Sue\", 3})), Return(Type(Dict<String, int>), Identifier(grades))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseComplexListLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "func List<int> main() {List<int> grades = [1, 2]; return grades;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(List<int>), Identifier(main), Parameters(), " +
                "Block(Declaration(Type(List<int>), Identifier(grades), " +
                "Elements([1, 2])), Return(Type(List<int>), Identifier(grades))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseComplexTupleLiteral() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "func Tuple<int, bool> main() {Tuple<int, bool> info = <1, true>; return info;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(Tuple<int, bool>), Identifier(main), Parameters(), " +
                "Block(Declaration(Type(Tuple<int, bool>), Identifier(info), " +
                "Elements(<1, true>)), Return(Type(Tuple<int, bool>), Identifier(info))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }
}
