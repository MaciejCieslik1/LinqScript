package test_lexer;

import lexer.Lexer;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.*;
import org.junit.jupiter.api.Test;
import source_reader.Position;
import source_reader.SourceReader;

import java.io.IOException;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestLexer {
    @Test
    void nextTokenIf() throws IOException, LexicalError {
        String input = "if";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IF, "if", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIfWhitespaces() throws IOException, LexicalError {
        String input = "   if   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IF, "if", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenElif() throws IOException, LexicalError {
        String input = "elif";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ELIF, "elif", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenElifWhitespaces() throws IOException, LexicalError {
        String input = "   elif   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ELIF, "elif", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenElse() throws IOException, LexicalError {
        String input = "else";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ELSE, "else", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenElseWhitespaces() throws IOException, LexicalError {
        String input = "   else   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ELSE, "else", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenWhile() throws IOException, LexicalError {
        String input = "while";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_WHILE, "while", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenWhileWhitespaces() throws IOException, LexicalError {
        String input = "   while   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_WHILE, "while", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenForEach() throws IOException, LexicalError {
        String input = "forEach";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FOREACH, "forEach", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenForEachWhitespaces() throws IOException, LexicalError {
        String input = "   forEach   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FOREACH, "forEach", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIn() throws IOException, LexicalError {
        String input = "in";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IN, "in", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenInWhitespaces() throws IOException, LexicalError {
        String input = "   in   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IN, "in", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFunction() throws IOException, LexicalError {
        String input = "func";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FUNCTION, "func", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFunctionWhitespaces() throws IOException, LexicalError {
        String input = "   func   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FUNCTION, "func", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenReturn() throws IOException, LexicalError {
        String input = "return";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_RETURN, "return", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenReturnWhitespaces() throws IOException, LexicalError {
        String input = "   return   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_RETURN, "return", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTrue() throws IOException, LexicalError {
        String input = "true";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_TRUE, "true",
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTrueWhitespaces() throws IOException, LexicalError {
        String input = "   true   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_TRUE, "true",
                new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFalse() throws IOException, LexicalError {
        String input = "false";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_FALSE, "false",
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFalseWhitespaces() throws IOException, LexicalError {
        String input = "   false   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_FALSE, "false",
                new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenVoid() throws IOException, LexicalError {
        String input = "void";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_VOID, "void", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenVoidWhitespaces() throws IOException, LexicalError {
        String input = "   void   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_VOID, "void", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenInt() throws IOException, LexicalError {
        String input = "int";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT, "int", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntWhitespaces() throws IOException, LexicalError {
        String input = "   int   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT, "int", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloat() throws IOException, LexicalError {
        String input = "float";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT, "float", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloatWhitespaces() throws IOException, LexicalError {
        String input = "   float   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT, "float", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenBool() throws IOException, LexicalError {
        String input = "bool";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL, "bool", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenBoolWhitespaces() throws IOException, LexicalError {
        String input = "   bool   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL, "bool", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenChar() throws IOException, LexicalError {
        String input = "char";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR, "char", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharWhitespaces() throws IOException, LexicalError {
        String input = "   char   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR, "char", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFuncid() throws IOException, LexicalError {
        String input = "funcid";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FUNCID, "funcid", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFuncidWhitespaces() throws IOException, LexicalError {
        String input = "   funcid   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FUNCID, "funcid", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenString() throws IOException, LexicalError {
        String input = "String";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING, "String", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringWhitespaces() throws IOException, LexicalError {
        String input = "   String   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING, "String", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTuple() throws IOException, LexicalError {
        String input = "Tuple";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_TUPLE, "Tuple", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTupleWhitespaces() throws IOException, LexicalError {
        String input = "   Tuple   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_TUPLE, "Tuple", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenList() throws IOException, LexicalError {
        String input = "List";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LIST, "List", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenListWhitespaces() throws IOException, LexicalError {
        String input = "   List   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LIST, "List", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDict() throws IOException, LexicalError {
        String input = "Dict";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DICT, "Dict", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDictWhitespaces() throws IOException, LexicalError {
        String input = "   Dict   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DICT, "Dict", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFrom() throws IOException, LexicalError {
        String input = "from";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FROM, "from", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFromWhitespaces() throws IOException, LexicalError {
        String input = "   from   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FROM, "from", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSelect() throws IOException, LexicalError {
        String input = "select";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SELECT, "select", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSelectWhitespaces() throws IOException, LexicalError {
        String input = "   select   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SELECT, "select", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenWhere() throws IOException, LexicalError {
        String input = "where";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_WHERE, "where", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenWhereWhitespaces() throws IOException, LexicalError {
        String input = "   where   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_WHERE, "where", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenOrderBy() throws IOException, LexicalError {
        String input = "orderBy";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ORDER_BY, "orderBy", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenOrderByWhitespaces() throws IOException, LexicalError {
        String input = "   orderBy   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ORDER_BY, "orderBy", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDesc() throws IOException, LexicalError {
        String input = "desc";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DESC, "desc", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDescWhitespaces() throws IOException, LexicalError {
        String input = "   desc   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DESC, "desc", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAsc() throws IOException, LexicalError {
        String input = "asc";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ASC, "asc", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAscWhitespaces() throws IOException, LexicalError {
        String input = "   asc   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ASC, "asc", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTake() throws IOException, LexicalError {
        String input = "take";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_TAKE, "take", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTakeWhitespaces() throws IOException, LexicalError {
        String input = "   take   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_TAKE, "take", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCount() throws IOException, LexicalError {
        String input = "count";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COUNT, "count", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCountWhitespaces() throws IOException, LexicalError {
        String input = "   count   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COUNT, "count", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSum() throws IOException, LexicalError {
        String input = "sum";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SUM, "sum", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSumWhitespaces() throws IOException, LexicalError {
        String input = "   sum   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SUM, "sum", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMax() throws IOException, LexicalError {
        String input = "max";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MAX, "max", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMaxWhitespaces() throws IOException, LexicalError {
        String input = "   max   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MAX, "max", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMin() throws IOException, LexicalError {
        String input = "min";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MIN, "min", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMinWhitespaces() throws IOException, LexicalError {
        String input = "   min   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MIN, "min", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenPlus() throws IOException, LexicalError {
        String input = "+";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_PLUS, "+", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenPlusWhitespaces() throws IOException, LexicalError {
        String input = "   +   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_PLUS, "+", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMinus() throws IOException, LexicalError {
        String input = "-";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MINUS, "-", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMinusWhitespaces() throws IOException, LexicalError {
        String input = "   -   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MINUS, "-", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMultiplication() throws IOException, LexicalError {
        String input = "*";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MULTIPLICATION, "*", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMultiplicationWhitespaces() throws IOException, LexicalError {
        String input = "   *   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MULTIPLICATION, "*", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDivision() throws IOException, LexicalError {
        String input = "/";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DIVISION, "/", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDivisionWhitespaces() throws IOException, LexicalError {
        String input = "   /   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DIVISION, "/", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAssignment() throws IOException, LexicalError {
        String input = "=";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ASSIGNMENT, "=", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAssignmentWhitespaces() throws IOException, LexicalError {
        String input = "   =   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ASSIGNMENT, "=", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenEqual() throws IOException, LexicalError {
        String input = "==";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_EQUAL, "==", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenEqualWhitespaces() throws IOException, LexicalError {
        String input = "   ==   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_EQUAL, "==", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenNotEqual() throws IOException, LexicalError {
        String input = "!=";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_NOT_EQUAL, "!=", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenNotEqualWhitespaces() throws IOException, LexicalError {
        String input = "   !=   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_NOT_EQUAL, "!=", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLess() throws IOException, LexicalError {
        String input = "<";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LESS, "<", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLessWhitespaces() throws IOException, LexicalError {
        String input = "   <   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LESS, "<", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenGreater() throws IOException, LexicalError {
        String input = ">";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_GREATER, ">", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenGreaterWhitespaces() throws IOException, LexicalError {
        String input = "   >   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_GREATER, ">", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLessEqual() throws IOException, LexicalError {
        String input = "<=";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LESS_EQUAL, "<=", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLessEqualWhitespaces() throws IOException, LexicalError {
        String input = "   <=   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LESS_EQUAL, "<=", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenGreaterEqual() throws IOException, LexicalError {
        String input = ">=";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_GREATER_EQUAL, ">=", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenGreaterEqualWhitespaces() throws IOException, LexicalError {
        String input = "   >=   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_GREATER_EQUAL, ">=", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAnd() throws IOException, LexicalError {
        String input = "and";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_AND, "and", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAndWhitespaces() throws IOException, LexicalError {
        String input = "   and   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_AND, "and", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenOr() throws IOException, LexicalError {
        String input = "or";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_OR, "or", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenOrWhitespaces() throws IOException, LexicalError {
        String input = "   or   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_OR, "or", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSemicolon() throws IOException, LexicalError {
        String input = ";";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SEMICOLON, ";", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSemicolonWhitespaces() throws IOException, LexicalError {
        String input = "   ;   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SEMICOLON, ";", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenColon() throws IOException, LexicalError {
        String input = ":";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COLON, ":", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenColonWhitespaces() throws IOException, LexicalError {
        String input = "   :   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COLON, ":", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenComma() throws IOException, LexicalError {
        String input = ",";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMA, ",", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCommaWhitespaces() throws IOException, LexicalError {
        String input = "   ,   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMA, ",", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDot() throws IOException, LexicalError {
        String input = ".";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DOT, ".", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDotWhitespaces() throws IOException, LexicalError {
        String input = "   .   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DOT, ".", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftBracket() throws IOException, LexicalError {
        String input = "(";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_BRACKET, "(", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftBracketWhitespaces() throws IOException, LexicalError {
        String input = "   (   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_BRACKET, "(", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightBracket() throws IOException, LexicalError {
        String input = ")";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_BRACKET, ")", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightBracketWhitespaces() throws IOException, LexicalError {
        String input = "   )   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_BRACKET, ")", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftSquareBracket() throws IOException, LexicalError {
        String input = "[";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_S_BRACKET, "[", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftSquareBracketWhitespaces() throws IOException, LexicalError {
        String input = "   [   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_S_BRACKET, "[", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightSquareBracket() throws IOException, LexicalError {
        String input = "]";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_S_BRACKET, "]", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightSquareBracketWhitespaces() throws IOException, LexicalError {
        String input = "   ]   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_S_BRACKET, "]", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftCurlyBracket() throws IOException, LexicalError {
        String input = "{";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_C_BRACKET, "{", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftCurlyBracketWhitespaces() throws IOException, LexicalError {
        String input = "   {   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_C_BRACKET, "{", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightCurlyBracket() throws IOException, LexicalError {
        String input = "}";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_C_BRACKET, "}", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightCurlyBracketWhitespaces() throws IOException, LexicalError {
        String input = "   }   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_C_BRACKET, "}", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenComment() throws IOException, LexicalError {
        String input = "//\n";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMENT, "//", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCommentWhitespaces() throws IOException, LexicalError {
        String input = "   //   \n";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMENT, "//   ", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCommentValue() throws IOException, LexicalError {
        String input = "// This is a comment@\n";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMENT, "// This is a comment@",
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCommentNewLine() throws IOException, LexicalError {
        String input = "// This is a comment\n int";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMENT, "// This is a comment",
                new Position(1, 1));

        assertEquals(correct, result);

        result = lexer.nextToken();
        correct = new Token(TokenType.T_INT, "int",
                new Position(2, 2));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntLitSingle() throws IOException, LexicalError {
        String input = "1";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, 1, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntLitSingleWhitespaces() throws IOException, LexicalError {
        String input = "   1   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, 1, new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntLitMultiple() throws IOException, LexicalError {
        String input = "123";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, 123, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntMax() throws IOException, LexicalError {
        String input = "2147483647";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, 2147483647,
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntMin() throws IOException, LexicalError {
        String input = "0";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, 0, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloatLitBasicLeadingZero() throws IOException, LexicalError {
        String input = "0.0";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        TokenType correctType = TokenType.T_FLOAT_LIT;
        float estimatedValue = 0.0f;
        float epsilon = 0.000001f;
        Position correctPosition = new Position(1, 1);

        assertEquals(correctType, result.type());
        assertEquals(estimatedValue, (float) result.value(), epsilon);
        assertEquals(correctPosition, result.position());
    }

    @Test
    void nextTokenFloatLitBasicLeadingZeroWhitespaces() throws IOException, LexicalError {
        String input = "   0.0   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        TokenType correctType = TokenType.T_FLOAT_LIT;
        float estimatedValue = 0.0f;
        float epsilon = 0.000001f;
        Position correctPosition = new Position(1, 4);

        assertEquals(correctType, result.type());
        assertEquals(estimatedValue, (float) result.value(), epsilon);
        assertEquals(correctPosition, result.position());
    }

    @Test
    void nextTokenFloatLitBasicLeadingOtherNumber() throws IOException, LexicalError {
        String input = "1.0";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        TokenType correctType = TokenType.T_FLOAT_LIT;
        float estimatedValue = 1.0f;
        float epsilon = 0.000001f;
        Position correctPosition = new Position(1, 1);

        assertEquals(correctType, result.type());
        assertEquals(estimatedValue, (float) result.value(), epsilon);
        assertEquals(correctPosition, result.position());
    }

    @Test
    void nextTokenFloatLitLeadingOtherNumbers() throws IOException, LexicalError {
        String input = "10.0";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        TokenType correctType = TokenType.T_FLOAT_LIT;
        float estimatedValue = 10.0f;
        float epsilon = 0.000001f;
        Position correctPosition = new Position(1, 1);

        assertEquals(correctType, result.type());
        assertEquals(estimatedValue, (float) result.value(), epsilon);
        assertEquals(correctPosition, result.position());
    }

    @Test
    void nextTokenFloatLitBackExtensions() throws IOException, LexicalError {
        String input = "1.024";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        TokenType correctType = TokenType.T_FLOAT_LIT;
        float estimatedValue = 1.024f;
        float epsilon = 0.000001f;
        Position correctPosition = new Position(1, 1);

        assertEquals(correctType, result.type());
        assertEquals(estimatedValue, (float) result.value(), epsilon);
        assertEquals(correctPosition, result.position());
    }

    @Test
    void nextTokenFloatLitBothExtensions() throws IOException, LexicalError {
        String input = "103.024";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        TokenType correctType = TokenType.T_FLOAT_LIT;
        float estimatedValue = 103.024f;
        float epsilon = 0.000001f;
        Position correctPosition = new Position(1, 1);

        assertEquals(correctType, result.type());
        assertEquals(estimatedValue, (float) result.value(), epsilon);
        assertEquals(correctPosition, result.position());
    }

    @Test
    void nextTokenFloatVerySmall() throws IOException, LexicalError {
        String input = "0.00001";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        TokenType correctType = TokenType.T_FLOAT_LIT;
        float estimatedValue = 0.00001f;
        float epsilon = 0.000001f;
        Position correctPosition = new Position(1, 1);

        assertEquals(correctType, result.type());
        assertEquals(estimatedValue, (float) result.value(), epsilon);
        assertEquals(correctPosition, result.position());
    }

    @Test
    void nextTokenBoolLitTrue() throws IOException, LexicalError {
        String input = "true";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_TRUE, "true",
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenBoolLitTrueWhitespaces() throws IOException, LexicalError {
        String input = "   true   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_TRUE, "true",
                new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenBoolLitFalse() throws IOException, LexicalError {
        String input = "false";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_FALSE, "false",
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenBoolLitFalseWhitespaces() throws IOException, LexicalError {
        String input = "   false   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_FALSE, "false",
                new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLit() throws IOException, LexicalError {
        String input = "'a'";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, 'a',
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitWhitespaces() throws IOException, LexicalError {
        String input = "   'a'   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, 'a',
                new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitNewLine() throws IOException, LexicalError {
        String input = "'\\n'";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, '\n',
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitTab() throws IOException, LexicalError {
        String input = "'\\t'";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, '\t',
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitSingleQuote() throws IOException, LexicalError {
        String input = "'''";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, '\'',
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitDoubleQuotes() throws IOException, LexicalError {
        String input = "'\\\"'";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, '"',
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitBackslash() throws IOException, LexicalError {
        String input = "'\\\\'";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, '\\', new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitSingleChar() throws IOException, LexicalError {
        String input = "\"a\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitSingleCharWhitespaces() throws IOException, LexicalError {
        String input = "   \"a\"   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitMultipleChars() throws IOException, LexicalError {
        String input = "\"abc\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "abc", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitSpecialChars() throws IOException, LexicalError {
        String input = "\"a\\\"b\\\\c\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a\"b\\c", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitSpecialCharsTab() throws IOException, LexicalError {
        String input = "\"a\\\\\\\"b\\t\\\\c\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a\\\"b\t\\c", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitSpecialCharsDoubleQuotes() throws IOException, LexicalError {
        String input = "\"a\\\"b\\\\\\\"\\\\c\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a\"b\\\"\\c", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitSpecialCharsPosixNewLine() throws IOException, LexicalError {
        String input = "\"a\\\"b\\\\\\n\\\\c\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a\"b\\\n\\c", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitSpecialCharsWindowsNewLine() throws IOException, LexicalError {
        String input = "\"a\\\"b\\\\\\r\\n\\\\c\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a\"b\\\r\n\\c", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitCommentSymbolInside() throws IOException, LexicalError {
        String input = "\"This is // a  string\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "This is // a  string",
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringMaxLength() throws IOException, LexicalError {
        String input = "\"" + "a".repeat(1024) + "\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a".repeat(1024),
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitEmptyString() throws IOException, LexicalError {
        String input = "\"\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "",
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierSingleChar() throws IOException, LexicalError {
        String input = "A";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "A", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierSingleCharWhitespaces() throws IOException, LexicalError {
        String input = "   A   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "A", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierSingleCharSmallLetter() throws IOException, LexicalError {
        String input = "a";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "a", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierUnderscore() throws IOException, LexicalError {
        String input = "_";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "_", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierMultipleChars() throws IOException, LexicalError {
        String input = "example_FunctioN6";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "example_FunctioN6", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierKeywordsConcat() throws IOException, LexicalError {
        String input = "ifwhile";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "ifwhile", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierMaxLength() throws IOException, LexicalError {
        String input = "\"" + "a".repeat(128) + "\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a".repeat(128),
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenEOF() throws IOException, LexicalError {
        String input = "";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_EOF, -1, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenEOFWhitespaces() throws IOException, LexicalError {
        String input = "   ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_EOF, -1, new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenInvalidLiteralErrorTooLongChar() {
        String input = "'ab'";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidLiteralError error = assertThrows(InvalidLiteralError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[InvalidLiteralError] file: test.ls line: 1 column: 1 communicate:"
                + " char must have exactly one symbol. Found: 'b'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenUnterminatedElementErrorChar() {
        String input = "'a";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        UnterminatedElementError error = assertThrows(UnterminatedElementError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[UnterminatedElementError] file: test.ls line: 1 column: 1 "
                + "communicate: Missing ' symbol as char ending. Found: 'EOF'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenUnterminatedElementErrorString() {
        String input = "\"abc";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        UnterminatedElementError error = assertThrows(UnterminatedElementError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[UnterminatedElementError] file: test.ls line: 1 column: 1 "
                + "communicate: Missing \" symbol as String ending. Found: 'EOF'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorInvalidIdentifierSymbol() {
        String input = "&";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidLiteralError error = assertThrows(InvalidLiteralError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[InvalidLiteralError] file: test.ls line: 1 column: 1 "
                + "communicate: Invalid symbol. Found: '&'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorInvalidIdentifierLeadingDigit() {
        String input = "2temp";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        NumberStructureError error = assertThrows(NumberStructureError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: Number cannot contain letters. Found: 't'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorIdentifierTooLong() {
        String input = "a".repeat(129);
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        IdentifierTooLongError error = assertThrows(IdentifierTooLongError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[IdentifierTooLongError] file: test.ls line: 1 column: 1 "
                + "communicate: Identifier cannot be longer than 128 chars. Found: '" + input + "'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorIntLeadingZero() {
        String input = "012";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        NumberStructureError error = assertThrows(NumberStructureError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: int cannot contain leading zero before other number. Found: '1'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenIntMinimalOverflow() {
        String input = "2147483648";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        NumberOverflowError error = assertThrows(NumberOverflowError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberOverflowError] file: test.ls line: 1 column: 1 "
                + "communicate: int overflow, value of the number is too big. Found: '" + input + "'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenIntBigOverflow() {
        String input = "212424423474622348";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        NumberOverflowError error = assertThrows(NumberOverflowError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberOverflowError] file: test.ls line: 1 column: 1 "
                + "communicate: int overflow, value of the number is too big. Found: '" + input + "'" ;

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorFloatDotEnding() {
        String input = "3.";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        NumberStructureError error = assertThrows(NumberStructureError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: Missing fractional part of number. Found: EOF";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorFloatDotEndingNextLetter() {
        String input = "3.a";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        NumberStructureError error = assertThrows(NumberStructureError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: Missing fractional part of number. Found: 'a'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorFloatManyDots() {
        String input = "1.5.4";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        NumberStructureError error = assertThrows(NumberStructureError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: Multiple dots are forbidden. Found: '.'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorFloatTooManyNumbersBeforeDot() {
        String input = "01.1";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        NumberStructureError error = assertThrows(NumberStructureError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: int cannot contain leading zero before other number. Found: '1'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorStringTooLong() {
        String input = "\"" + "a".repeat(1025) + "\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        StringTooLongError error = assertThrows(StringTooLongError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[StringTooLongError] file: test.ls line: 1 column: 1 "
                + "communicate: String cannot be longer than 1024 chars. Found: '" + "a".repeat(1025) + "'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorStringInvalidEscapeChar() {
        String input = "\"\\c\"";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        UnknownEscapeSequenceError error = assertThrows(UnknownEscapeSequenceError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[UnknownEscapeSequenceError] file: test.ls line: 1 column: 1 "
                + "communicate: Unknown escape sequence. Found: '\\c'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenTestMultipleLinesAndColumns() throws IOException, LexicalError {
        String input = "int while \n 3232 \t == ";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        lexer.nextToken();
        lexer.nextToken();
        lexer.nextToken();
        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_EQUAL, "==",
                new Position(2, 12));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTestCommaAfterNumber() throws LexicalError, IOException {
        String input = "3,";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        lexer.nextToken();
        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMA, ",",
                new Position(1, 2));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTestMultipleTokensInRowIdentifierCheck() throws IOException, LexicalError {
        String input = "x=name;";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        lexer.nextToken();
        lexer.nextToken();
        lexer.nextToken();
        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SEMICOLON, ";",
                new Position(1, 7));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTestMultipleTokensInRowKeywordCheck() throws IOException, LexicalError {
        String input = "x=if;";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        lexer.nextToken();
        lexer.nextToken();
        lexer.nextToken();
        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SEMICOLON, ";",
                new Position(1, 5));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTestMultipleTokensInRowNumberCheck() throws IOException, LexicalError {
        String input = "x=5;";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        lexer.nextToken();
        lexer.nextToken();
        lexer.nextToken();
        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SEMICOLON, ";",
                new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTestMultipleTokensInRowStringCheck() throws IOException, LexicalError {
        String input = "x=\"word\";";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        lexer.nextToken();
        lexer.nextToken();
        lexer.nextToken();
        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SEMICOLON, ";",
                new Position(1, 9));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTestMultipleTokensInRowCharCheck() throws IOException, LexicalError {
        String input = "x='a';";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        lexer.nextToken();
        lexer.nextToken();
        lexer.nextToken();
        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SEMICOLON, ";",
                new Position(1, 6));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTestMultipleTokensInRowSymbolCheck() throws IOException, LexicalError {
        String input = "x=5";
        SourceReader sr = new SourceReader("test.ls", new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        lexer.nextToken();
        lexer.nextToken();
        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, 5,
                new Position(1, 3));

        assertEquals(correct, result);
    }
}
