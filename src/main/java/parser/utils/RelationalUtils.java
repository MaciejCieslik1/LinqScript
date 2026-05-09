package parser.utils;

import lexer.TokenType;
import parser.nodes.expression_nodes.operators.RelationalOperator;

public class RelationalUtils {
    public static boolean isRelationalOperator(TokenType type) {
        return type == TokenType.T_EQUAL || type == TokenType.T_NOT_EQUAL || type == TokenType.T_LESS ||
                type == TokenType.T_LESS_EQUAL || type == TokenType.T_GREATER || type == TokenType.T_GREATER_EQUAL;
    }

    public static RelationalOperator mapToRelationalOperator(TokenType type) {
        return switch (type) {
            case T_EQUAL         -> RelationalOperator.EQUAL;
            case T_NOT_EQUAL     -> RelationalOperator.NOT_EQUAL;
            case T_LESS          -> RelationalOperator.LESS;
            case T_LESS_EQUAL    -> RelationalOperator.LESS_EQUAL;
            case T_GREATER       -> RelationalOperator.GREATER;
            case T_GREATER_EQUAL -> RelationalOperator.GREATER_EQUAL;
            default -> null;
        };
    }
}
