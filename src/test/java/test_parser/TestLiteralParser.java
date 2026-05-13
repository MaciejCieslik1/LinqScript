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
        String input = "func funcid main() {return \"Test\";}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(funcid)), Identifier(main), Parameters([]), Block([Statement(Return(Expression(String(Test))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseStringLiteral() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func String main() {return \"Test\";}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(String)), Identifier(main), Parameters([]), Block([Statement(Return(Expression(String(Test))))]))]";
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
        String correctVisualization = "Program[Function(ReturnType(Type(Dict<Type(String), Type(int)>)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(Dict<Type(String), Type(int)>), Identifier(grades), Expression(Dict{String(Bob): int(4), String(Sue): int(3)}))), Statement(Return(Expression(Identifier(grades))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseComplexListLiteral() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func List<int> main() {List<int> grades = [1, 2]; return grades;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(List<Type(int)>)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(List<Type(int)>), Identifier(grades), Expression(List[int(1), int(2)]))), Statement(Return(Expression(Identifier(grades))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseComplexTupleLiteral() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func Tuple<int, bool> main() {Tuple<int, bool> info = <1, true>; return info;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(ReturnType(Type(Tuple<Type(int), Type(bool)>)), Identifier(main), Parameters([]), Block([Statement(Declaration(Type(Tuple<Type(int), Type(bool)>), Identifier(info), Expression(Tuple<int(1), bool(true)>))), Statement(Return(Expression(Identifier(info))))]))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseListInvalidMissingLessSign() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {List int> nums = [1, 2];}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseListInvalidEmptyTypeArgs() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {List<> nums = [1, 2];}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseListInvalidMissingGreaterSign() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {List<int nums = [1, 2];}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseListInvalidLiteralMissingBracket() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {List<int> nums = 1, 2];}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseListInvalidLiteralUnterminated() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {List<int> nums = [1, 2;}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseTupleInvalidMissingLessSign() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple int, String> t = <1, \"a\">;}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseTupleInvalidMissingGreaterSign() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int, int t = <1, 2>;}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseTupleInvalidNotOpened() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int, int> t = 1, 2>;}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseTupleInvalidNotClosed() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int, int> t = <1, 2;}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseTupleInvalidTrailingCommaInTypes() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int, int,> t = <1, 2>;}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseTupleInvalidLiteralMissingComma() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int, int> t = <1 2>;}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseTupleInvalidLiteralEmpty() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Tuple<int> t = <>;}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseDictInvalidMissingLessSign() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict int, int> d = {1: 1};}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseDictInvalidIncompleteTypes() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int> d = {1: 1};}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseDictLiteralMissingComma() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: 1 2: 2};}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseDictLiteralTrailingComma() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: 1,};}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseDictLiteralInvalidKeyPair() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: 2: 3};}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseDictLiteralUnterminated() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: 2 ;}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseDictLiteralMissingValue() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: };}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseDictMissingOpeningBracket() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = 1: 1};}";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }

    @Test
    public void parseDictMissingClosingBracket() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func void main() {Dict<int, int> d = {1: 1;";
        Parser parser = Utils.createParser(input);

        assertThrows(ErrorHandlerError.class, parser::parse);
    }
}
