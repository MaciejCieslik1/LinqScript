package test_parser;

import lexer.exceptions.LexicalError;
import org.junit.jupiter.api.Test;
import parser.ErrorHandler;
import parser.Parser;
import parser.exceptions.ParserError;
import parser.nodes.Node;
import parser.nodes.ProgramNode;
import parser.nodes.literal_nodes.IntLitNode;
import parser.nodes.operator_nodes.AdditiveOperatorNode;
import parser.nodes.operator_nodes.UnaryOperatorNode;
import parser.nodes.operator_nodes.operator_enums.AdditiveOperator;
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
    public void parseAdditiveExpression() throws IOException, SourceReaderError, LexicalError, ParserError {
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
}
