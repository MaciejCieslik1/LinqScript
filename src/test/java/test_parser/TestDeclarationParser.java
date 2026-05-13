package test_parser;

import lexer.exceptions.LexicalError;
import org.junit.jupiter.api.Test;
import parser.ErrorHandler;
import parser.Parser;
import parser.exceptions.ErrorHandlerError;
import parser.exceptions.NotIdentifierError;
import parser.exceptions.ParserError;
import parser.exceptions.UnexpectedTokenError;
import parser.nodes.ProgramNode;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class TestDeclarationParser {
    @Test
    public void parseDeclarationPrimitive() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=1;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(int(1))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationComplex() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {List<int> x=[1, 2];}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(List<Type(int)>), Identifier(x), Expression(List[int(1), int(2)])))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationFromVariable() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=y;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(Identifier(y))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationFromFunc() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=getName();}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(FunctionCall(LeftSide(Identifier(getName)), Arguments([])))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationFromCollectionIndexCall() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=names[0];}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(IndexCall(Object(Identifier(names)), Index(int(0))))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationFromCollectionMethodCall() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=names.size();}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(MethodCall(Object(Identifier(names)), Identifier(size), ArgumentsList([])))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationTypeConversion() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=toInt('3');}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(FunctionCall(LeftSide(Identifier(toInt)), Arguments([char(3)])))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationLinq() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {List<Tuple<String, int>> x=from name, grade in grades where grade > 2 orderBy grade desc take 1 select name, grade;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(List<Type(Tuple<Type(String), Type(int)>)>), Identifier(x), Expression(LinQuery(FirstColumn(Identifier(name)), SecondColumn(Identifier(grade)), Source(Identifier(grades)), Condition(Relational(GREATER, Identifier(grade), int(2))), OrderBy(Identifier(grade)), IsAscending(false), TakeAmount(int(1)), SelectResult(ExpressionList([Identifier(name), Identifier(grade)]))))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationLinqWithAggregateFunction() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {List<Tuple<String, int>> x=from name, grade in grades where grade > 2 orderBy grade desc take 1 select max(name);}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(List<Type(Tuple<Type(String), Type(int)>)>), Identifier(x), Expression(LinQuery(FirstColumn(Identifier(name)), SecondColumn(Identifier(grade)), Source(Identifier(grades)), Condition(Relational(GREATER, Identifier(grade), int(2))), OrderBy(Identifier(grade)), IsAscending(false), TakeAmount(int(1)), SelectResult(AggregateFunction(T_MAX, Identifier(name)))))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationAdditive() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=4+3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(Additive(PLUS, int(4), int(3)))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationMultiplicative() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {int x=4*3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(int), Identifier(x), Expression(Multiplicative(MULTIPLICATION, int(4), int(3)))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationLogical() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {bool x=true and false;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(bool), Identifier(x), Expression(Logical(AND, bool(true), bool(false)))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseDeclarationRelational() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
        String input = "func void main() {bool x=1>2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(void)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(bool), Identifier(x), Expression(Relational(GREATER, int(1), int(2)))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

//    @Test
//    public void parseDeclarationInvalidLValueLiteral() throws IOException,
//            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
//        String input = "func void main() {int 5=3;}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(NotIdentifierError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[[NotIdentifierError] line: 1 column: 23 communicate: Cannot declare literal, " +
//                "identifier needed. Found: '5']", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseDeclarationInvalidMissingIdentifier() throws IOException,
//            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
//        String input = "func void main() {int =2;}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(NotIdentifierError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[UnexpectedTokenError] line: 1 column: 23 communicate: Unexpected token occurred. " +
//                "Found: '='", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseDeclarationInvalidCollectionIndexUsage() throws LexicalError, SourceReaderError, IOException, ParserError, ErrorHandlerError {
//        String input = "func void main() {int x[0]=2;}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(UnexpectedTokenError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[UnexpectedTokenError] line: 1 column: 24 communicate: Cannot declare " +
//            " collection's element as identifier. Found: '['", resultErrorHandler.getErrors().get(0).getMessage());
//    }
//
//    @Test
//    public void parseDeclarationInvalidAbandonedType() throws IOException,
//            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
//        String input = "func void main() {int;}";
//        Parser parser = Utils.createParser(input);
//
//        parser.parse();
//        ErrorHandler resultErrorHandler = parser.getErrorHandler();
//        assertInstanceOf(NotIdentifierError.class, resultErrorHandler.getErrors().get(0));
//        assertEquals("[NotIdentifierError] line: 1 column: 23 communicate: Missing identifier after type. " +
//                "Found: ';'", resultErrorHandler.getErrors().get(0).getMessage());
//    }
}
