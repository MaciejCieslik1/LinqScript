package test_lexer;

import lexer.Lexer;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.InvalidLiteralError;
import lexer.exceptions.InvalidTokenError;
import lexer.exceptions.UnterminatedElementError;
import org.junit.jupiter.api.Test;
import source_reader.Position;
import source_reader.SourceReader;

import java.io.IOException;
import java.io.StringReader;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestLexer {
    @Test
    void nextTokenIf() throws IOException {
        String input = "if";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IF, "if", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIfWhitespaces() throws IOException {
        String input = "   if   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IF, "if", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenElif() throws IOException {
        String input = "elif";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ELIF, "elif", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenElifWhitespaces() throws IOException {
        String input = "   elif   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ELIF, "elif", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenElse() throws IOException {
        String input = "else";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ELSE, "else", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenElseWhitespaces() throws IOException {
        String input = "   else   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ELSE, "else", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenWhile() throws IOException {
        String input = "while";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_WHILE, "while", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenWhileWhitespaces() throws IOException {
        String input = "   while   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_WHILE, "while", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenForEach() throws IOException {
        String input = "forEach";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FOREACH, "forEach", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenForEachWhitespaces() throws IOException {
        String input = "   forEach   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FOREACH, "forEach", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIn() throws IOException {
        String input = "in";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IN, "in", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenInWhitespaces() throws IOException {
        String input = "   in   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IN, "in", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFunction() throws IOException {
        String input = "function";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FUNCTION, "function", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFunctionWhitespaces() throws IOException {
        String input = "   function   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FUNCTION, "function", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenReturn() throws IOException {
        String input = "return";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_RETURN, "return", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenReturnWhitespaces() throws IOException {
        String input = "   return   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_RETURN, "return", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTrue() throws IOException {
        String input = "true";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_TRUE, "true", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTrueWhitespaces() throws IOException {
        String input = "   true   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_TRUE, "true", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFalse() throws IOException {
        String input = "false";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FALSE, "false", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFalseWhitespaces() throws IOException {
        String input = "   false   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FALSE, "false", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenVoid() throws IOException {
        String input = "void";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_VOID, "void", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenVoidWhitespaces() throws IOException {
        String input = "   void   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_VOID, "void", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenInt() throws IOException {
        String input = "int";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT, "int", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntWhitespaces() throws IOException {
        String input = "   int   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT, "int", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloat() throws IOException {
        String input = "float";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT, "float", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloatWhitespaces() throws IOException {
        String input = "   float   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT, "float", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenBool() throws IOException {
        String input = "bool";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL, "bool", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenBoolWhitespaces() throws IOException {
        String input = "   bool   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL, "bool", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenChar() throws IOException {
        String input = "char";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR, "char", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharWhitespaces() throws IOException {
        String input = "   char   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR, "char", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFuncid() throws IOException {
        String input = "funcid";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FUNCID, "funcid", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFuncidWhitespaces() throws IOException {
        String input = "   funcid   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FUNCID, "funcid", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenString() throws IOException {
        String input = "String";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING, "String", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringWhitespaces() throws IOException {
        String input = "   String   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING, "String", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTuple() throws IOException {
        String input = "Tuple";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_TUPLE, "Tuple", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTupleWhitespaces() throws IOException {
        String input = "   Tuple   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_TUPLE, "Tuple", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenList() throws IOException {
        String input = "List";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LIST, "List", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenListWhitespaces() throws IOException {
        String input = "   List   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LIST, "List", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDict() throws IOException {
        String input = "Dict";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DICT, "Dict", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDictWhitespaces() throws IOException {
        String input = "   Dict   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DICT, "Dict", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFrom() throws IOException {
        String input = "from";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FROM, "from", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFromWhitespaces() throws IOException {
        String input = "   from   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FROM, "from", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSelect() throws IOException {
        String input = "select";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SELECT, "select", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSelectWhitespaces() throws IOException {
        String input = "   select   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SELECT, "select", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenWhere() throws IOException {
        String input = "where";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_WHERE, "where", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenWhereWhitespaces() throws IOException {
        String input = "   where   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_WHERE, "where", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenOrderBy() throws IOException {
        String input = "orderBy";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ORDER_BY, "orderBy", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenOrderByWhitespaces() throws IOException {
        String input = "   orderBy   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ORDER_BY, "orderBy", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDesc() throws IOException {
        String input = "desc";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DESC, "desc", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDescWhitespaces() throws IOException {
        String input = "   desc   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DESC, "desc", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAsc() throws IOException {
        String input = "asc";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ASC, "asc", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAscWhitespaces() throws IOException {
        String input = "   asc   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ASC, "asc", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTake() throws IOException {
        String input = "take";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_TAKE, "take", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenTakeWhitespaces() throws IOException {
        String input = "   take   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_TAKE, "take", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCount() throws IOException {
        String input = "count";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COUNT, "count", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCountWhitespaces() throws IOException {
        String input = "   count   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COUNT, "count", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSum() throws IOException {
        String input = "sum";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SUM, "sum", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSumWhitespaces() throws IOException {
        String input = "   sum   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SUM, "sum", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMax() throws IOException {
        String input = "max";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MAX, "max", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMaxWhitespaces() throws IOException {
        String input = "   max   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MAX, "max", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMin() throws IOException {
        String input = "min";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MIN, "min", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMinWhitespaces() throws IOException {
        String input = "   min   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MIN, "min", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenPlus() throws IOException {
        String input = "+";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_PLUS, "+", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenPlusWhitespaces() throws IOException {
        String input = "   +   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_PLUS, "+", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMinus() throws IOException {
        String input = "-";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MINUS, "-", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMinusWhitespaces() throws IOException {
        String input = "   -   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MINUS, "-", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMultiplication() throws IOException {
        String input = "*";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MULTIPLICATION, "*", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenMultiplicationWhitespaces() throws IOException {
        String input = "   *   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_MULTIPLICATION, "*", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDivision() throws IOException {
        String input = "/";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DIVISION, "/", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDivisionWhitespaces() throws IOException {
        String input = "   /   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DIVISION, "/", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAssignment() throws IOException {
        String input = "=";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ASSIGNMENT, "=", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAssignmentWhitespaces() throws IOException {
        String input = "   =   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_ASSIGNMENT, "=", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenEqual() throws IOException {
        String input = "==";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_EQUAL, "==", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenEqualWhitespaces() throws IOException {
        String input = "   ==   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_EQUAL, "==", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenNotEqual() throws IOException {
        String input = "!=";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_NOT_EQUAL, "!=", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenNotEqualWhitespaces() throws IOException {
        String input = "   !=   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_NOT_EQUAL, "!=", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLess() throws IOException {
        String input = "<";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LESS, "<", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLessWhitespaces() throws IOException {
        String input = "   <   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LESS, "<", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenGreater() throws IOException {
        String input = ">";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_GREATER, ">", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenGreaterWhitespaces() throws IOException {
        String input = "   >   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_GREATER, ">", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLessEqual() throws IOException {
        String input = "<=";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LESS_EQUAL, "<=", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLessEqualWhitespaces() throws IOException {
        String input = "   <=   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_LESS_EQUAL, "<=", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenGreaterEqual() throws IOException {
        String input = ">=";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_GREATER_EQUAL, ">=", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenGreaterEqualWhitespaces() throws IOException {
        String input = "   >=   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_GREATER_EQUAL, ">=", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAnd() throws IOException {
        String input = "and";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_AND, "and", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenAndWhitespaces() throws IOException {
        String input = "   and   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_AND, "and", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenOr() throws IOException {
        String input = "or";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_OR, "or", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenOrWhitespaces() throws IOException {
        String input = "   or   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_OR, "or", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSemicolon() throws IOException {
        String input = ";";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SEMICOLON, ";", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenSemicolonWhitespaces() throws IOException {
        String input = "   ;   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_SEMICOLON, ";", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenColon() throws IOException {
        String input = ":";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COLON, ":", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenColonWhitespaces() throws IOException {
        String input = "   :   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COLON, ":", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenComma() throws IOException {
        String input = ",";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMA, ",", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCommaWhitespaces() throws IOException {
        String input = "   ,   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMA, ",", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDot() throws IOException {
        String input = ".";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DOT, ".", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenDotWhitespaces() throws IOException {
        String input = "   .   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_DOT, ".", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftBracket() throws IOException {
        String input = "(";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_BRACKET, "(", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftBracketWhitespaces() throws IOException {
        String input = "   (   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_BRACKET, "(", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightBracket() throws IOException {
        String input = ")";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_BRACKET, ")", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightBracketWhitespaces() throws IOException {
        String input = "   )   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_BRACKET, ")", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftSquareBracket() throws IOException {
        String input = "[";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_S_BRACKET, "[", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftSquareBracketWhitespaces() throws IOException {
        String input = "   [   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_S_BRACKET, "[", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightSquareBracket() throws IOException {
        String input = "]";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_S_BRACKET, "]", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightSquareBracketWhitespaces() throws IOException {
        String input = "   ]   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_S_BRACKET, "]", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftCurlyBracket() throws IOException {
        String input = "{";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_C_BRACKET, "{", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenLeftCurlyBracketWhitespaces() throws IOException {
        String input = "   {   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_L_C_BRACKET, "{", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightCurlyBracket() throws IOException {
        String input = "}";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_C_BRACKET, "}", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenRightCurlyBracketWhitespaces() throws IOException {
        String input = "   }   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_R_C_BRACKET, "}", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenComment() throws IOException {
        String input = "//";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMENT, "//", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCommentWhitespaces() throws IOException {
        String input = "   //   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMENT, "//", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCommentValue() throws IOException {
        String input = "// This is a comment@";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMENT, "// This is a comment@",
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCommentNewLine() throws IOException {
        String input = "// This is a comment\n int";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_COMMENT, "// This is a comment",
                new Position(1, 1));

        assertEquals(correct, result);

        result = lexer.nextToken();
        correct = new Token(TokenType.T_INT, "int",
                new Position(2, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntLitSingle() throws IOException {
        String input = "1";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, 1, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntLitSingleWhitespaces() throws IOException {
        String input = "   1   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, 1, new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntLitMultiple() throws IOException {
        String input = "123";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, 123, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntMax() throws IOException {
        String input = "2147483647";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, 2147483647,
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIntMin() throws IOException {
        String input = "0";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, 0, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloatLitBasicLeadingZero() throws IOException {
        String input = "0.0";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT_LIT, 0.0f, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloatLitBasicLeadingZeroWhitespaces() throws IOException {
        String input = "   0.0   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT_LIT, 0.0f, new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloatLitBasicLeadingOtherNumber() throws IOException {
        String input = "1.0";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT_LIT, 1.0f, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloatLitLeadingOtherNumbers() throws IOException {
        String input = "10.0";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT_LIT, 10.0f, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloatLitBackExtensions() throws IOException {
        String input = "1.024";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT_LIT, 1.024f, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloatLitBothExtensions() throws IOException {
        String input = "103.024";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT_LIT, 103.024f, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloatMin() throws IOException {
        String input = "0.0";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT_LIT, 0.0, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenFloatMultipleZeros() throws IOException {
        String input = "0.00000000";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT_LIT, 0.00000000,
                new Position(1, 1));

        assertEquals(correct, result);
    }


    @Test
    void nextTokenFloatVerySmall() throws IOException {
        String input = "0.00000001";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_FLOAT_LIT, 0.00000001,
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenBoolLitTrue() throws IOException {
        String input = "true";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_TRUE, true, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenBoolLitTrueWhitespaces() throws IOException {
        String input = "   true   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_TRUE, true, new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenBoolLitFalse() throws IOException {
        String input = "false";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_FALSE, false, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenBoolLitFalseWhitespaces() throws IOException {
        String input = "   false   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_BOOL_LIT_FALSE, false, new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLit() throws IOException {
        String input = "'a'";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, 'a', new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitWhitespaces() throws IOException {
        String input = "   'a'   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, 'a', new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitNewLine() throws IOException {
        String input = "'\n'";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, '\n', new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitCarriage() throws IOException {
        String input = "'\r'";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, '\r', new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitTab() throws IOException {
        String input = "'\t'";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, '\t', new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitSingleQuote() throws IOException {
        String input = "'''";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, '\'', new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitDoubleQuotes() throws IOException {
        String input = "\"";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, '"', new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenCharLitBackslash() throws IOException {
        String input = "\\";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_CHAR_LIT, '\\', new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitSingleChar() throws IOException {
        String input = "\"a\"";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitSingleCharWhitespaces() throws IOException {
        String input = "   \"a\"   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitMultipleChars() throws IOException {
        String input = "\"abc\"";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "abc", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitSpecialChars() throws IOException {
        String input = "\"a\"b\\c\"";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "a\"b\\c", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenStringLitCommentSymbolInside() throws IOException {
        String input = "\"This is // a  string\"";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_STRING_LIT, "\"This is // a  string\"",
                new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierSingleChar() throws IOException {
        String input = "A";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "A", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierSingleCharWhitespaces() throws IOException {
        String input = "   A   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "A", new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierSingleCharSmallLetter() throws IOException {
        String input = "a";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "a", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierUnderscore() throws IOException {
        String input = "_";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "_", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierMultipleChars() throws IOException {
        String input = "example_FunctioN6";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "example_FunctioN6", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenIdentifierKeywordsConcat() throws IOException {
        String input = "ifwhile";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_IDENTIFIER, "ifwhile", new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenEOF() throws IOException {
        String input = "";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_EOF, -1, new Position(1, 1));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenEOFWhitespaces() throws IOException {
        String input = "   ";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_EOF, -1, new Position(1, 4));

        assertEquals(correct, result);
    }

    @Test
    void nextTokenInvalidLiteralErrorTooLongChar() {
        String input = "'ab'";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidLiteralError error = assertThrows(InvalidLiteralError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[InvalidLiteralError] file: test.ls line: 1 column: 1 communicate:"
                + " char must have exactly one symbol";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidLiteralInvalidEscapeChar() {
        String input = "'\f'";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidLiteralError error = assertThrows(InvalidLiteralError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[InvalidLiteralError] file: test.ls line: 1 column: 1 communicate:"
                + " Invalid escape character";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenUnterminatedElementErrorChar() {
        String input = "'a";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        UnterminatedElementError error = assertThrows(UnterminatedElementError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[UnterminatedElementError] file: test.ls line: 1 column: 1 "
                + "communicate: Missing ' symbol as char ending";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenUnterminatedElementErrorString() {
        String input = "\"abc";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        UnterminatedElementError error = assertThrows(UnterminatedElementError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[UnterminatedElementError] file: test.ls line: 1 column: 1 "
                + "communicate: Missing ' symbol as String ending";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorInvalidIdentifierSymbol() {
        String input = "&";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidTokenError error = assertThrows(InvalidTokenError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[InvalidToken] file: test.ls line: 1 column: 1 "
                + "communicate: Unknown symbol";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorInvalidIdentifierLeadingDigit() {
        String input = "2temp";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidTokenError error = assertThrows(InvalidTokenError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[InvalidToken] file: test.ls line: 1 column: 1 "
                + "communicate: Identifier cannot start with number";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorIntLeadingZero() {
        String input = "012";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidTokenError error = assertThrows(InvalidTokenError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: int cannot contain leading zero before other number";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenIntMinimalOverflow() throws IOException {
        String input = "2147483648";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidTokenError error = assertThrows(InvalidTokenError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberOverflowError] file: test.ls line: 1 column: 1 "
                + "communicate: int overflow, value of the number is too big";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenIntBigOverflow() throws IOException {
        String input = "212424423474622348";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidTokenError error = assertThrows(InvalidTokenError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberOverflowError] file: test.ls line: 1 column: 1 "
                + "communicate: int overflow, value of the number is too big";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorFloatWithComma() {
        String input = "3,14";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidTokenError error = assertThrows(InvalidTokenError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: Invalid symbol in identifier";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorFloatDotEnding() {
        String input = "3.";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidTokenError error = assertThrows(InvalidTokenError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: Missing fractional part of number";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorFloatDotBeginning() {
        String input = ".5";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidTokenError error = assertThrows(InvalidTokenError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: Missing integral part of number";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorFloatManyDots() {
        String input = "1.5.4";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidTokenError error = assertThrows(InvalidTokenError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: multiple dots are forbidden";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenInvalidTokenErrorFloatTooManyNumbersBeforeDot() {
        String input = "01.1";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        InvalidTokenError error = assertThrows(InvalidTokenError.class, lexer::nextToken);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NumberStructureError] file: test.ls line: 1 column: 1 "
                + "communicate: float cannot contain leading zero before other number";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    void nextTokenTestMultipleLinesAndColumns() throws IOException {
        String input = "int while \n 3232 \t == ";
        SourceReader sr = new SourceReader(new StringReader(input));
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
    void nextTokenTestMultipleTokensInRow() throws IOException {
        String input = "x=5";
        SourceReader sr = new SourceReader(new StringReader(input));
        Lexer lexer = new Lexer(sr, "test.ls");

        lexer.nextToken();
        lexer.nextToken();
        lexer.nextToken();
        Token result = lexer.nextToken();
        Token correct = new Token(TokenType.T_INT_LIT, "5",
                new Position(1, 3));

        assertEquals(correct, result);
    }
}