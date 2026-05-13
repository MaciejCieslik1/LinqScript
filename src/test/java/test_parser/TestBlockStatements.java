package test_parser;

import lexer.exceptions.LexicalError;
import org.junit.jupiter.api.Test;
import parser.ErrorHandler;
import parser.Parser;
import parser.exceptions.*;
import parser.nodes.ProgramNode;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;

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

//    @Test
//    public void parseBlockInvalidSingleLiteral() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
//        String input = "func void main() {2;}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(UnexpectedTokenError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[UnexpectedTokenError] line: 1 column: 19 communicate: Abandoned literal. " +
//            "Found: '2'", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseBlockInvalidSingleSemicolon() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
//        String input = "func void main() {;}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(UnexpectedTokenError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[UnexpectedTokenError] line: 1 column: 19 communicate: No statement found " +
//                "before ';'.", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseBlockInvalidNotClosedBlock() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
//        String input = "func void main() {";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(NotClosedBracketError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[NotClosedBracketError] line: 1 column: 19 communicate: Block not closed. " +
//                "Found: 'EOF'.", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseBlockInvalidNotOpenedBlock() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
//        String input = "func void main() }";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(NotOpenedBracketError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[NotOpenedBracketError] line: 1 column: 18 communicate: Block not opened " +
//                "before closing. Found: '}'.", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseIfInvalidNoCondition() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
//        String input = "func void main() {if () {}}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(MissingOperandError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[MissingOperandError] line: 1 column: 23 communicate: Empty condition " +
//                "in if statement. Found: ')'.", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseIfInvalidDeclarationInCondition() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
//        String input = "func void main() {if (int x = 0;) {}}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(UnexpectedTokenError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[UnexpectedTokenError] line: 1 column: 23 communicate: Unexpected token " +
//                "as condition. Found: 'int'.", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseIfInvalidStatementNoCondition() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
//        String input = "func void main() {if (getName();) {}}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(StatementAsConditionError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[StatementAsConditionError] line: 1 column: 32 communicate: Statement instead" +
//                "of condition. Found: ';'.", resultErrorHandler.getErrors().get(0).getMessage());
//    }
}
