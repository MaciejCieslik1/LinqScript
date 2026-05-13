package test_parser;

import lexer.exceptions.LexicalError;
import org.junit.jupiter.api.Test;
import parser.ErrorHandler;
import parser.Parser;
import parser.exceptions.ErrorHandlerError;;
import parser.exceptions.ParserError;
import parser.nodes.ProgramNode;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class TestExpressionsParser {
    @Test
    public void parseExpressionUseIndex() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=y[0];}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(IndexCall(Object(Identifier(y)), Index(int(0))))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseExpressionUseDoubleIndex() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=y[0][1];}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(IndexCall(Object(IndexCall(Object(Identifier(y)), Index(int(0)))), Index(int(1))))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseExpressionUseMethod() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=y.getName();}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(MethodCall(Object(Identifier(y)), Identifier(getName), ArgumentsList([])))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseExpressionUseDoubleMethod() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=y.getName().size();}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(MethodCall(Object(MethodCall(Object(Identifier(y)), Identifier(getName), ArgumentsList([]))), Identifier(size), ArgumentsList([])))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseExpressionUseMethodIndex() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=y.getName()[0];}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(IndexCall(Object(MethodCall(Object(Identifier(y)), Identifier(getName), ArgumentsList([]))), Index(int(0))))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseExpressionUseIndexMethod() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=y[0].getName();}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(MethodCall(Object(IndexCall(Object(Identifier(y)), Index(int(0)))), Identifier(getName), ArgumentsList([])))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseExpressionInvalidAbandonedIndex() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=[0]}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseExpressionInvalidAbandonedMethod() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=.getName()}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseExpressionInvalidMethodIndexMismatch() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=.[0]}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }
}
