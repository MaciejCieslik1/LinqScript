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

public class TestOperatorExpressionsParser {
    @Test
    public void parseUnaryExpressionNegation() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return -3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Unary(int(-3)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAdditiveExpressionPlus() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return 4+2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Additive(+, int(4), int(2)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAdditiveExpressionMinus() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return 4-2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Additive(-, int(4), int(2)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseMultiplicativeExpressionMultiplication() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 4*2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(*, int(4), int(2)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseMultiplicativeExpressionDivision() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 4/2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(/, int(4), int(2)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAdditiveExpressionDoubleAdd() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return \"word\" + 4 + 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Additive(+, Additive(+, String(\"word\"), int(4)), int(2)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAdditiveExpressionDoubleSubtract() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 8 - 4 - 'a';}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Additive(-, Additive(-, int(8), int(4)), char('a')))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseMultiplicativeExpressionDoubleMul() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 8 * 4 * true;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(*, Multiplicative(*, int(8), int(4)), bool(true)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseMultiplicativeExpressionDoubleDiv() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 8 / 4 / 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(/, Multiplicative(/, int(8), int(4)), int(2)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAdditiveExpressionSamePriority() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 8 + 4 - 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Additive(-, Additive(+, int(8), int(4)), int(2))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseMultiplicativeExpressionSamePriority() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 8 * 4 / 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(/, Multiplicative(*, int(8), int(4)), int(2)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionMulPriority() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 4 + 2 * 3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(*, Additive(+, int(4), int(2)), int(3)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionDivPriority() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 4.5 + 2 / 3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(/, Additive(+, float(4.5), int(4)), int(3)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionManyFactors() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 4 + 2 / 3 - 4 * 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Additive(-, Additive(-, int(4), Multiplicative(/, int(2), int(3)), Multiplicative(*, int(4), int(2))))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithUnary() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return -5 / 3.14;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(/, Unary(-, int(5), float(3.14)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithDoubleUnary() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 5 - - 3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Additive(-, int(5), Unary(-, float(3.14)), int(3))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithBrackets() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return (5 + 4) * 3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(*, Additive(+, int(5), int(4)), int(3))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithBracketsUnary() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return -(5 + 4) * 3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(*, Unary(-, Additive(+, int(5), int(4)), int(3)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithBracketsThreeFactorsIn() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return (5 - 2 + 4) * 3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(*, Additive(+, Additive(-, int(5), int(2)), 4), int(3))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithBracketsAdvancedExample() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return 4 / - (5 - 2 + 4) + 3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Additive(+, Multiplicative(/, int(4), Unary(-, Additive(+, Additive(-, int(5), int(2)), int(4)), int(3))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionAnd() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return true and false;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Logical(and, bool(true), bool(false)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionOr() throws IOException, SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return true or false;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Logical(or, bool(true), bool(false)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionPriorityAndFirst() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return true and false or 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Logical(or, Logical(and, bool(true), bool(false)), int(2))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionPriorityOrFirst() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return true or false and 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Logical(and, Logical(or, bool(true), bool(false)), int(2))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionBracket() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return (true or false) and 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Logical(and, Logical(or, bool(true), bool(false)), int(2))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionBracketUnary() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return -(true or false) and 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Logical(and, Unary(-, Logical(or, bool(true), bool(false)), int(2)))))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionLess() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 < 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(<, int(1), int(2)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionGreater() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 > 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(>, int(1), int(2)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionLessEqual() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 <= 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(<=, int(1), int(2)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionGreaterEqual() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 >= 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(>=, int(1), int(2)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionEqual() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 == 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(==, int(1), int(2)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionNotEqual() throws IOException, SourceReaderError, LexicalError,
            ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 != 2;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(!=, int(1), int(2)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionMultipleSameHighPriority() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 < 2 > 3;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(>, Relational(<, int(1), int(2)), int(3)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionMultipleSameLowPriority() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 != 2 == true;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(==, Relational(!=, int(1), int(2)), bool(true)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionMultipleDifferentPriority() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 != 2 < true;}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(!=, int(1), Relational(<, int(2), bool(true)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionBracketSameLowPriority() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 != (2 == true);}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(!=, int(1), Relational(==, int(2), bool(true)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionBracketSameHighPriority() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 <= (2 > true);}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(<=, int(1), Relational(>, int(2), bool(true)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseRelationalExpressionBracketDifferentPriority() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return 1 >= (2 == true);}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Relational(>=, int(1), Relational(==, int(2), bool(true)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionManyBrackets() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return (1 + 2) * (3 - 4);}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(*, Additive(+, int(1), int(2)), Additive(-, int(3), int(4)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionNestedBrackets() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return ((1 + 2) * 3);}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(*, Additive(+, int(1), int(2)), int(3))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionNestedBracketsInnerBracketSecond() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "func int main() {return (3 * (1 + 2));}";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[Function(Type(int), Identifier(main), Parameters(), " +
                "Block(Return(Type(int), Value(Multiplicative(*, int(3), Additive(+, int(1), int(2)))))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseExpressionInvalidMissingOperand() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "5 + ;";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(MissingOperandError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[MissingOperandError] line: 1 column: 5 "
                + "communicate: Missing operand after '+' operator. Found: 'EOF'", resultErrorHandler.getErrors().get(0).getMessage());
    }

    @Test
    public void parseExpressionInvalidMissingOperandTwoOperators() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "5 + *;";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(MissingOperandError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[MissingOperandError] line: 1 column: 5 "
                + "communicate: Missing operand after '+' operator. Found: '*'", resultErrorHandler.getErrors().get(0).getMessage());
    }

    @Test
    public void parseExpressionInvalidUnexpectedToken() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "5 + 3 4;";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(UnexpectedTokenError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[UnexpectedTokenError] line: 1 column: 7 "
                + "communicate: Unexpected token after token '3'. Found: '4'", resultErrorHandler.getErrors().get(0).getMessage());
    }

    @Test
    public void parseExpressionInvalidMissingSemicolon() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "5 + 3";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(MissingSemicolonError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[MissingSemicolonError] line: 1 column: 6 "
                + "communicate: Missing semicolon at the end of expression/statement", resultErrorHandler.getErrors().get(0).getMessage());
    }

    @Test
    public void parseExpressionInvalidNoExpressionInBrackets() throws IOException, SourceReaderError,
            LexicalError, ParserError, ErrorHandlerError {
        String input = "5 + ();";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(NoExpressionInBracketsError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[NoExpressionInBracketsError] line: 1 column: 6 "
                + "communicate: Missing expression inside '()' brackets", resultErrorHandler.getErrors().get(0).getMessage());
    }

    @Test
    public void parseExpressionInvalidNoExpressionInBracketsButSingleOperand() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "5 + (3);";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(NoExpressionInBracketsError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[NoExpressionInBracketsError] line: 1 column: 6 "
                + "communicate: Missing expression inside '()' brackets. Found: '3'", resultErrorHandler.getErrors().get(0).getMessage());
    }

    @Test
    public void parseExpressionInvalidUnexpectedTokenSingleOperator() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "5 + (+);";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(UnexpectedTokenError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[UnexpectedTokenError] line: 1 column: 6 "
                + "communicate: Missing operand before operator. Found: '('", resultErrorHandler.getErrors().get(0).getMessage());
    }

    @Test
    public void parseExpressionInvalidNotClosedBracket() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "(4 - 2;";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(NotClosedBracketError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[NotClosedBracketError] line: 1 column: 7 "
                + "communicate: Missing closing bracket ')'. Found: ';'", resultErrorHandler.getErrors().get(0).getMessage());
    }

    @Test
    public void parseExpressionInvalidNotClosedBracketNestedBrackets() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "(4 - (2 + 3);";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(NotClosedBracketError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[NotClosedBracketError] line: 1 column: 6 "
                + "communicate: Missing closing bracket ')'. Found: '('", resultErrorHandler.getErrors().get(0).getMessage());
    }

    @Test
    public void parseExpressionInvalidNotOpenedBracket() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "4 - 2);";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(NotOpenedBracketError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[NotOpenedBracketError] line: 1 column: 6 "
                + "communicate: Missing opening bracket '('", resultErrorHandler.getErrors().get(0).getMessage());
    }

    @Test
    public void parseExpressionInvalidNotOpenedBracketNestedBrackets() throws IOException,
            SourceReaderError, LexicalError, ParserError, ErrorHandlerError {
        String input = "(4 * 4) - 2);";
        Parser parser = Utils.createParser(input);

        parser.parse();
        ErrorHandler resultErrorHandler = parser.getErrorHandler();
        assertInstanceOf(NotOpenedBracketError.class, resultErrorHandler.getErrors().get(0));
        assertEquals("[NotOpenedBracketError] line: 1 column: 12 "
                + "communicate: Missing opening bracket '('" , resultErrorHandler.getErrors().get(0).getMessage());
    }
}
