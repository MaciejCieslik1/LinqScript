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


public class TestLiteralParser {
    @Test
    public void parseBoolLiteralTrue() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func bool main() {return true;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(bool)), Identifier(main), Parameters([]), Block([Statement(Return(Expression(bool(true))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseBoolLiteralFalse() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func bool main() {return false;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(bool)), Identifier(main), Parameters([]), Block([Statement(Return(Expression(bool(false))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseIntLiteral() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return 523;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(int)), Identifier(main), Parameters([]), Block([Statement(Return(Expression(int(523))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseFloatLiteral() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func float main() {return 123.13;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(float)), Identifier(main), Parameters([]), Block([Statement(Return(Expression(float(123.13))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseCharLiteral() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func char main() {return 'a';}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(char)), Identifier(main), Parameters([]), Block([Statement(Return(Expression(char(a))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseFuncidLiteral() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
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
    public void parseStringLiteral() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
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
    public void parseComplexDictLiteral() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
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
    public void parseComplexListLiteral() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func List<int> main() {List<int> grades = [1, 2]; return grades;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(List<Type(int)>)), Identifier(main), Parameters([]), " +
                "Block([Statement(Declaration(Type(List<Type(int)>), Identifier(grades), " +
                "Expression(List[int(1), int(2)]))), Statement(Return(Expression(Identifier(grades)))))])]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseComplexTupleLiteral() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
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

    @Test
    public void parseListInvalidMissingLessSign() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {List int> nums = [1, 2];}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(CollectionConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[CollectionConstructionError] line: 1 column: 24 communicate: Expected '<' after 'List'. Found: 'int'.", resultErrorHandler.toString());
    }

    @Test
    public void parseListInvalidEmptyTypeArgs() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {List<> nums = [1, 2];}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(CollectionConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[CollectionConstructionError] line: 1 column: 25 communicate: Type expected inside '<>'. Found: '>'", resultErrorHandler.toString());
    }

    @Test
    public void parseListInvalidMissingGreaterSign() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {List<int nums = [1, 2];}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(CollectionConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[CollectionConstructionError] line: 1 column: 28 communicate: Expected '>' to close type definition. Found: 'nums'", resultErrorHandler.toString());
    }

    @Test
    public void parseListInvalidLiteralMissingBracket() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {List<int> nums = 1, 2];}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(CollectionConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[CollectionConstructionError] line: 1 column: 36 communicate: Expression expected after '='. Found: '1'", resultErrorHandler.toString());
    }

    @Test
    public void parseListInvalidLiteralUnterminated() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {List<int> nums = [1, 2;}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(CollectionConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[CollectionConstructionError] line: 1 column: 41 communicate: Expected ']' to close list literal. Found: ';'", resultErrorHandler.toString());
    }

    @Test
    public void parseTupleInvalidMissingLessSign() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple int, String> t = <1, \"a\">;}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(TupleConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[TupleConstructionError] line: 1 column: 25 communicate: Expected '<' after 'Tuple'. Found: 'int'", resultErrorHandler.toString());
    }

    @Test
    public void parseTupleInvalidMissingGreaterSign() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int, int t = <1, 2>;}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(TupleConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[TupleConstructionError] line: 1 column: 34 communicate: Expected '>' after tuple types. Found: 't'", resultErrorHandler.toString());
    }

    @Test
    public void parseTupleInvalidNotOpened() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int, int> t = 1, 2>;}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(TupleConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[TupleConstructionError] line: 1 column: 44 communicate: Expression expected after '='. Found: '1'", resultErrorHandler.toString());
    }

    @Test
    public void parseTupleInvalidNotClosed() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int, int> t = <1, 2;}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(TupleConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[TupleConstructionError] line: 1 column: 44 communicate: Expected '>' to close tuple literal. Found: ';'", resultErrorHandler.toString());
    }

    @Test
    public void parseTupleInvalidTrailingCommaInTypes() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int, int,> t = <1, 2>;}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(TupleConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[TupleConstructionError] line: 1 column: 33 communicate: Type expected after ','. Found: '>'", resultErrorHandler.toString());
    }

    @Test
    public void parseTupleInvalidLiteralMissingComma() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int, int> t = <1 2>;}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(TupleConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[TupleConstructionError] line: 1 column: 42 communicate: Expected ',' between tuple elements. Found: '2'", resultErrorHandler.toString());
    }

    @Test
    public void parseTupleInvalidLiteralEmpty() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int> t = <>;}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(TupleConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[TupleConstructionError] line: 1 column: 35 communicate: Expression expected inside tuple literal. Found: '>'", resultErrorHandler.toString());
    }

    @Test
    public void parseDictInvalidMissingLessSign() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict int, int> d = {1: 1};}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(DictConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[DictConstructionError] line: 1 column: 24 communicate: Expected '<' after 'Dict'. Found: 'int'", resultErrorHandler.toString());
    }

    @Test
    public void parseDictInvalidIncompleteTypes() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int> d = {1: 1};}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(DictConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[DictConstructionError] line: 1 column: 27 communicate: Dictionary requires two types separated by ','. Found: '>'", resultErrorHandler.toString());
    }

    @Test
    public void parseDictLiteralMissingComma() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: 1 2: 2};}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(DictConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[DictConstructionError] line: 1 column: 44 communicate: Expected ',' between dictionary entries. Found: '2'", resultErrorHandler.toString());
    }

    @Test
    public void parseDictLiteralTrailingComma() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: 1,};}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(DictConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[DictConstructionError] line: 1 column: 44 communicate: Key-value pair expected after ','. Found: '}'", resultErrorHandler.toString());
    }

    @Test
    public void parseDictLiteralInvalidKeyPair() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: 2: 3};}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(DictConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[DictConstructionError] line: 1 column: 43 communicate: Expected ',' or '}' after value. Found: ':'", resultErrorHandler.toString());
    }

    @Test
    public void parseDictLiteralUnterminated() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: 2 ;}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(DictConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[DictConstructionError] line: 1 column: 44 communicate: Expected '}' to close dict literal. Found: ';'", resultErrorHandler.toString());
    }

    @Test
    public void parseDictLiteralMissingValue() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: };}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(DictConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[DictConstructionError] line: 1 column: 42 communicate: Expression expected after ':'. Found: '}'", resultErrorHandler.toString());
    }

    @Test
    public void parseDictMissingOpeningBracket() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = 1: 1};}";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(DictConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[DictConstructionError] line: 1 column: 39 communicate: Expression expected after '='. Found: '1'", resultErrorHandler.toString());
    }

    @Test
    public void parseDictMissingClosingBracket() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: 1;";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(DictConstructionError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[DictConstructionError] line: 1 column: 39 communicate: Expected '}' or ','. Found: ';'", resultErrorHandler.toString());
    }
}
