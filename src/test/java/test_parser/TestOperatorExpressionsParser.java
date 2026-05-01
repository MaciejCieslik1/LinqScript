package test_parser;

import lexer.exceptions.LexicalError;
import org.junit.jupiter.api.Test;
import parser.ErrorHandler;
import parser.Parser;
import parser.exceptions.ParserError;
import parser.nodes.ProgramNode;
import parser.nodes.literal_nodes.IntLitNode;
import parser.nodes.operator_nodes.AdditiveOperatorNode;
import parser.nodes.operator_nodes.MultiplicativeOperatorNode;
import parser.nodes.operator_nodes.UnaryOperatorNode;
import parser.nodes.operator_nodes.operator_enums.AdditiveOperator;
import parser.nodes.operator_nodes.operator_enums.MultiplicativeOperator;
import source_reader.Position;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class TestOperatorExpressionsParser {
    @Test
    public void parseUnaryExpressionNegation() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "-3";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        ProgramNode correct = new ProgramNode(
                new ArrayList<>(List.of(
                    new UnaryOperatorNode(
                            new Position(1, 1),
                            new IntLitNode(new Position(1, 2), 3)))));
        String correctVisualization = "Program[unary(-, int(3))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correct, result);
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAdditiveExpressionPlus() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "4+2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        ProgramNode correct = new ProgramNode(
                new ArrayList<>(List.of(
                        new AdditiveOperatorNode(
                                new Position(1, 1),
                                new IntLitNode(new Position(1, 1), 4),
                                new IntLitNode(new Position(1, 3), 2),
                                AdditiveOperator.PLUS))));
        String correctVisualization = "Program[additive(+, int(4), int(2))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correct, result);
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAdditiveExpressionMinus() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "4-2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        ProgramNode correct = new ProgramNode(
                new ArrayList<>(List.of(
                        new AdditiveOperatorNode(
                                new Position(1, 1),
                                new IntLitNode(new Position(1, 1), 4),
                                new IntLitNode(new Position(1, 3), 2),
                                AdditiveOperator.MINUS))));
        String correctVisualization = "Program[additive(-, int(4), int(2))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correct, result);
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseMultiplicativeExpressionMultiplication() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "4*2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        ProgramNode correct = new ProgramNode(
                new ArrayList<>(List.of(
                        new MultiplicativeOperatorNode(
                                new Position(1, 1),
                                new IntLitNode(new Position(1, 1), 4),
                                new IntLitNode(new Position(1, 3), 2),
                                MultiplicativeOperator.MULTIPLICATION))));
        String correctVisualization = "Program[multiplicative(*, int(4), int(2))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correct, result);
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseMultiplicativeExpressionDivision() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "4/2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        ProgramNode correct = new ProgramNode(
                new ArrayList<>(List.of(
                        new MultiplicativeOperatorNode(
                                new Position(1, 1),
                                new IntLitNode(new Position(1, 1), 4),
                                new IntLitNode(new Position(1, 3), 2),
                                MultiplicativeOperator.DIVISION))));
        String correctVisualization = "Program[multiplicative(/, int(4), int(2))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correct, result);
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAdditiveExpressionDoubleAdd() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "\"word\" + 4 + 2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[additive(+, additive(+, String(word), int(4)), int(2))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAdditiveExpressionDoubleSubtract() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "8 - 4 - 'a'";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[additive(-, additive(-, int(8), int(4)), char(a)]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseMultiplicativeExpressionDoubleMul() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "8 * 4 * true";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[multiplicative(*, multiplicative(*, int(8), int(4)), bool(true))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseMultiplicativeExpressionDoubleDiv() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "8 / 4 / 2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[multiplicative(/, multiplicative(/, int(8), int(4)), int(2))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseAdditiveExpressionSamePriority() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "8 + 4 - 2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[additive(-, additive(+, int(8), int(4)), int(2))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseMultiplicativeExpressionSamePriority() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "8 * 4 / 2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[multiplicative(/, multiplicative(*, int(8), int(4)), int(2))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionMulPriority() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "4 + 2 * 3";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        ProgramNode correct = new ProgramNode(
                new ArrayList<>(List.of(
                        new AdditiveOperatorNode(
                                new Position(1, 1),
                                new IntLitNode(new Position(1, 1), 4),
                                new MultiplicativeOperatorNode(
                                        new Position(1, 5),
                                        new IntLitNode(new Position(1, 5), 2),
                                        new IntLitNode(new Position(1, 9), 3),
                                        MultiplicativeOperator.MULTIPLICATION),
                                AdditiveOperator.PLUS))));
        String correctVisualization = "Program[additive(+, int(4), multiplicative(*, int(2), int(3)))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correct, result);
        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionDivPriority() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "4.5 + 2 / 3";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[additive(-, float(4.5), multiplicative(/, int(2), int(3)))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionManyFactors() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "4 + 2 / 3 - 4 * 2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization =
            "Program[additive(-, additive(-, 4, multiplicative(/, int(2), int(3)), multiplicative(*, int(4), int(2)))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithUnary() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "-5 / 3.14";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[multiplicative(/, unary(-, float(3.14)), int(3))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithDoubleUnary() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "5 - - 3";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[additive(-, int(5), unary(-, float(3.14)), int(3))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithBrackets() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "(5 + 4) * 3";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[multiplicative(*, additive(+, int(5), int(4)), int(3))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithBracketsUnary() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "-(5 + 4) * 3";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization = "Program[multiplicative(*, unary(-, additive(+, int(5), int(4))), int(3))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithBracketsThreeFactorsIn() throws IOException, SourceReaderError,
            LexicalError, ParserError {
        String input = "(5 - 2 + 4) * 3";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization =
            "Program[multiplicative(*, additive(+, additive(-, 5, 2), 4), int(3))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseArithmeticExpressionWithBracketsAdvancedExample() throws IOException, SourceReaderError,
            LexicalError, ParserError {
        String input = "4 / - (5 - 2 + 4) + 3";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization =
            "Program[additive(+, multiplicative(/, int(4), unary(-, additive(+, additive(-, int(5), int(2)), "
            + "int(4)), int(3)))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionAnd() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "true and false";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization =
                "Program[logical(and, bool(true), bool(false)]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionOr() throws IOException, SourceReaderError, LexicalError, ParserError {
        String input = "true or false";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization =
                "Program[logical(or, bool(true), bool(false)]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionPriorityAndFirst() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "true and false or 2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization =
                "Program[logical(or, logical(and, bool(true), bool(false)), int(2)]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionPriorityOrFirst() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "true or false and 2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization =
                "Program[logical(or, bool(true), logical(and, bool(false), int(2)))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionBracket() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "(true or false) and 2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization =
                "Program[logical(and, logical(or, bool(true), bool(false)), int(2))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }

    @Test
    public void parseLogicalExpressionBracketUnary() throws IOException, SourceReaderError, LexicalError,
            ParserError {
        String input = "-(true or false) and 2";
        Parser parser = Utils.createParser(input);

        ProgramNode result = parser.parse();
        String correctVisualization =
                "Program[logical(and, unary(-, logical(or, bool(true), bool(false))), int(2))]";
        ErrorHandler correctErrorHandler = new ErrorHandler();

        assertEquals(correctVisualization, result.toString());
        assertEquals(correctErrorHandler, parser.getErrorHandler());
    }
}
