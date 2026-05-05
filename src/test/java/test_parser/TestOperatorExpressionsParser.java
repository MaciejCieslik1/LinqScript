package test_parser;

import lexer.exceptions.LexicalError;
import org.junit.jupiter.api.Test;
import parser.ErrorHandler;
import parser.Parser;
import parser.exceptions.MissingOperandError;
import parser.exceptions.ParserError;
import parser.exceptions.UnexpectedTokenError;
import parser.nodes.ProgramNode;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestOperatorExpressionsParser {
    @Test
    public void parseUnaryExpressionNegation() throws IOException, SourceReaderError, LexicalError, ParserError {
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
    public void parseAdditiveExpressionPlus() throws IOException, SourceReaderError, LexicalError, ParserError {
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
    public void parseAdditiveExpressionMinus() throws IOException, SourceReaderError, LexicalError, ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            LexicalError, ParserError {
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
            LexicalError, ParserError {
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
    public void parseLogicalExpressionAnd() throws IOException, SourceReaderError, LexicalError, ParserError {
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
    public void parseLogicalExpressionOr() throws IOException, SourceReaderError, LexicalError, ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            ParserError {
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
            LexicalError, ParserError {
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
            LexicalError, ParserError {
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
            LexicalError, ParserError {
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
            LexicalError, ParserError {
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
            LexicalError, ParserError {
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
            LexicalError, ParserError {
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
            LexicalError, ParserError {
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
            LexicalError, ParserError {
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
            SourceReaderError, LexicalError, ParserError {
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
            LexicalError {
        String input = "5 + ;";
        Parser parser = Utils.createParser(input);

        MissingOperandError error = assertThrows(MissingOperandError.class, parser::parse);
        String expectedMessage = error.getMessage();
        String correctMessage = "[MissingOperandError] line: 1 column: 5 "
                + "communicate: Missing operand after '+' operator. Found: 'EOF'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    public void parseExpressionInvalidMissingOperandTwoOperators() throws IOException, SourceReaderError,
            LexicalError {
        String input = "5 + *;";
        Parser parser = Utils.createParser(input);

        MissingOperandError error = assertThrows(MissingOperandError.class, parser::parse);
        String expectedMessage = error.getMessage();
        String correctMessage = "[MissingOperandError] line: 1 column: 5 "
                + "communicate: Missing operand after '+' operator. Found: '*'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    public void parseExpressionInvalidUnexpectedToken() throws IOException, SourceReaderError,
            LexicalError {
        String input = "5 + 3 4;";
        Parser parser = Utils.createParser(input);

        UnexpectedTokenError error = assertThrows(UnexpectedTokenError.class, parser::parse);
        String expectedMessage = error.getMessage();
        String correctMessage = "[UnexpectedTokenError] line: 1 column: 7 "
                + "communicate: Unexpected token after token '3'. Found: '4'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    public void parseExpressionInvalidMissingSemicolon() throws IOException, SourceReaderError,
            LexicalError {
        String input = "5 + 3";
        Parser parser = Utils.createParser(input);

        UnexpectedTokenError error = assertThrows(UnexpectedTokenError.class, parser::parse);
        String expectedMessage = error.getMessage();
        String correctMessage = "[MissingSemicolonError] line: 1 column: 6 "
                + "communicate: Missing semicolon at the end of expression/statement";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    public void parseExpressionInvalidNoExpressionInBrackets() throws IOException, SourceReaderError,
            LexicalError {
        String input = "5 + ();";
        Parser parser = Utils.createParser(input);

        UnexpectedTokenError error = assertThrows(UnexpectedTokenError.class, parser::parse);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NoExpressionInBracketsError] line: 1 column: 6 "
                + "communicate: Missing expression inside '()' brackets";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    public void parseExpressionInvalidNoExpressionInBracketsButSingleOperand() throws IOException,
            SourceReaderError, LexicalError {
        String input = "5 + (3);";
        Parser parser = Utils.createParser(input);

        UnexpectedTokenError error = assertThrows(UnexpectedTokenError.class, parser::parse);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NoExpressionInBracketsError] line: 1 column: 7 "
                + "communicate: Missing expression inside '()' brackets. Found: '3'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    public void parseExpressionInvalidUnexpectedTokenSingleOperator() throws IOException,
            SourceReaderError, LexicalError {
        String input = "5 + (+);";
        Parser parser = Utils.createParser(input);

        UnexpectedTokenError error = assertThrows(UnexpectedTokenError.class, parser::parse);
        String expectedMessage = error.getMessage();
        String correctMessage = "[UnexpectedTokenError] line: 1 column: 6 "
                + "communicate: Missing operand before operator. Found: '('";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    public void parseExpressionInvalidNotClosedBracket() throws IOException,
            SourceReaderError, LexicalError {
        String input = "(4 - 2;";
        Parser parser = Utils.createParser(input);

        UnexpectedTokenError error = assertThrows(UnexpectedTokenError.class, parser::parse);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NotClosedBracketError] line: 1 column: 7 "
                + "communicate: Missing closing bracket ')'. Found: ';'";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    public void parseExpressionInvalidNotClosedBracketNestedBrackets() throws IOException,
            SourceReaderError, LexicalError {
        String input = "(4 - (2 + 3);";
        Parser parser = Utils.createParser(input);

        UnexpectedTokenError error = assertThrows(UnexpectedTokenError.class, parser::parse);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NotClosedBracketError] line: 1 column: 6 "
                + "communicate: Missing closing bracket ')'. Found: '('";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    public void parseExpressionInvalidNotOpenedBracket() throws IOException,
            SourceReaderError, LexicalError {
        String input = "4 - 2);";
        Parser parser = Utils.createParser(input);

        UnexpectedTokenError error = assertThrows(UnexpectedTokenError.class, parser::parse);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NotOpenedBracketError] line: 1 column: 6 "
                + "communicate: Missing opening bracket '('";

        assertEquals(correctMessage, expectedMessage);
    }

    @Test
    public void parseExpressionInvalidNotOpenedBracketNestedBrackets() throws IOException,
            SourceReaderError, LexicalError {
        String input = "(4 * 4) - 2);";
        Parser parser = Utils.createParser(input);

        UnexpectedTokenError error = assertThrows(UnexpectedTokenError.class, parser::parse);
        String expectedMessage = error.getMessage();
        String correctMessage = "[NotOpenedBracketError] line: 1 column: 12 "
                + "communicate: Missing opening bracket '('";

        assertEquals(correctMessage, expectedMessage);
    }
}
