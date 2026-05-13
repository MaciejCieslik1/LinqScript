package test_parser;

import lexer.exceptions.LexicalError;
import org.junit.jupiter.api.Test;
import parser.ErrorHandler;
import parser.Parser;
import parser.exceptions.*;
import parser.nodes.ProgramNode;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class TestBlockStatements {
    @Test
    public void parseBlockMultipleStatements() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=1; float y=2.0;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(int(1)))), Statement(Declaration(Type(float), Identifier(y), Expression(float(2.0))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseBlockEmpty() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseBlockIfInside() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {if(2 > 1) {}}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(If(Condition(Relational(GREATER, int(2), int(1))), Elifs([]), Block([]))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseBlockIfInsideWithElifs() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {if(2 > 1) {} elif(3 < 2) {} elif(true == false) {} else {}}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(If(Condition(Relational(GREATER, int(2), int(1))), Elifs([Condition(Relational(LESS, int(3), int(2))), Block([])), Condition(Relational(EQUAL, bool(true), bool(false))), Block([])), ]), Block([]))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseBlockWhileInside() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {while(2 > 1) {}}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(While(Condition(Relational(GREATER, int(2), int(1))), Block([])))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseBlockForEachInside() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {List<int> nums=[1, 2]; forEach(int i in nums) {}}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(List<Type(int)>), Identifier(nums), Expression(List[int(1), int(2)]))), Statement(ForEach(Iterator(Type(int), Identifier(i)), Collection(Expression(Identifier(nums))), Block([])))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseBlockReturnInside() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func int main() {return 0;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(int)), Identifier(main), Parameters([]), Block([Statement(Return(Expression(int(0))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseBlockInvalidSingleLiteral() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {2;}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseBlockInvalidSingleSemicolon() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {;}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseBlockInvalidNotClosedBlock() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseBlockInvalidNotOpenedBlock() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() }";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseIfInvalidNoCondition() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {if () {}}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseIfInvalidDeclarationInCondition() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {if (int x = 0;) {}}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseIfInvalidStatementNoCondition() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {if (getName();) {}}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }
}
