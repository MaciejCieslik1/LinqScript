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

public class TestAssigmentParser {
    @Test
    public void parseAssignmentPrimitive() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=1;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(int(1))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentComplex() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=[1, 2];}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(List[int(1), int(2)])))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentFromVariable() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=y;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(Identifier(y))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentToList() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x[0]=2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(IndexCall(Object(Identifier(x)), Index(int(0)))), ExpressionRight(int(2))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentToDict() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x[\"Bob\"]=2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(IndexCall(Object(Identifier(x)), Index(String(Bob)))), ExpressionRight(int(2))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentFromFunc() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=getName();}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(FunctionCall(LeftSide(Identifier(getName)), Arguments([])))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentFromCollectionIndexCall() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=names[0];}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(IndexCall(Object(Identifier(names)), Index(int(0))))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentFromCollectionMethodCall() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=names.size();}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(MethodCall(Object(Identifier(names)), Identifier(size), ArgumentsList([])))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentTypeConversion() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=toInt('3');}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(FunctionCall(LeftSide(Identifier(toInt)), Arguments([char(3)])))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentLinq() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=from name, grade in grades where grade > 2 orderBy grade desc take 1 select name, grade;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(LinQuery(FirstColumn(Identifier(name)), SecondColumn(Identifier(grade)), Source(Identifier(grades)), Condition(Relational(GREATER, Identifier(grade), int(2))), OrderBy(Identifier(grade)), IsAscending(false), TakeAmount(int(1)), SelectResult(ExpressionList([Identifier(name), Identifier(grade)]))))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentAdditive() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=4+3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(Additive(PLUS, int(4), int(3)))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentMultiplicative() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=4*3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(Multiplicative(MULTIPLICATION, int(4), int(3)))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentLogical() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=true and false;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(Logical(AND, bool(true), bool(false)))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAssignmentRelational() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {x=1>2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Assignment(ExpressionLeft(Identifier(x)), ExpressionRight(Relational(GREATER, int(1), int(2)))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

//    @Test
//    public void parseAssigmentInvalidLValueLiteral() throws IOException,
//            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
//        String input = "func void main() {5=3;}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(InvalidLeftPartOfAssignmentError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[InvalidLeftPartOfAssignmentError] line: 1 column: 19 "
//                + "communicate: Cannot assign value to the literal. Found: '5'", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseAssigmentInvalidLValueFuncCall() throws IOException,
//            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
//        String input = "func void main() {getName()=3;}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(InvalidLeftPartOfAssignmentError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[InvalidLeftPartOfAssignmentError] line: 1 column: 19 "
//                + "communicate: Cannot assign value to the function call. Found: 'getName'", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseAssigmentInvalidMissingRightSide() throws IOException,
//            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
//        String input = "func void main() {x=;}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(MissingOperandError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[MissingOperandError] line: 1 column: 21 "
//                + "communicate: Cannot find right side of assignment. Found: ';'", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseAssigmentInvalidMissingLeftSide() throws IOException,
//            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
//        String input = "func void main() {=2;}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(UnexpectedTokenError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[UnexpectedTokenError] line: 1 column: 19 communicate: Unexpected token " +
//                "occurred. Found: '='", resultErrorHandler.getErrors().get(0).getMessage());
//    }
}
