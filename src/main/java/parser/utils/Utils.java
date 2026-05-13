package parser.utils;

import lexer.Token;
import lexer.TokenType;
import parser.ErrorHandler;
import parser.exceptions.CollectionConstructionError;
import parser.exceptions.EOFError;
import parser.exceptions.NotIdentifierError;
import parser.nodes.expression_nodes.operators.RelationalOperator;
import source_reader.Position;

public class Utils {
    public static boolean isCorrectToken(TokenType targetToken, String targetTokenString, Token lastToken,
            ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                "Unexpected end of file"));
            return false;
        }
        else if (type != targetToken) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                "Expected '" + targetTokenString + "' after function parameters. Found: '" +
                            value + "'."));
            return false;
        }
        return true;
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

    public static boolean isCorrectCollectionCommaOrBracket(Token lastToken, ErrorHandler errorHandler,
            String filename, char collectionEnding) {
        TokenType collectionType = switch (collectionEnding) {
            case ')' -> TokenType.T_R_BRACKET;
            case ']' -> TokenType.T_R_S_BRACKET;
            case '}' ->  TokenType.T_R_C_BRACKET;
            case '>' -> TokenType.T_GREATER;
            default -> null;
        };

        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position, "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_COMMA) {
            if (collectionType == null || (type != TokenType.T_R_BRACKET && type != TokenType.T_R_S_BRACKET &&
                    type != TokenType.T_R_C_BRACKET  && type != TokenType.T_GREATER)) {
                errorHandler.addError(new CollectionConstructionError(filename, position,
                        "Expected ',' to separate types in collection. Found: '" + value + "'."));
                return false;
            }
        }
        return true;
    }

    public static boolean isTokenAggregateFunction(TokenType type) {
        return type == TokenType.T_COUNT || type == TokenType.T_SUM || type == TokenType.T_MAX ||
            type == TokenType.T_MIN;
    }

    public static boolean isTokenRelational(TokenType type) {
        return type ==  TokenType.T_LESS || type == TokenType.T_GREATER || type == TokenType.T_EQUAL ||
                type == TokenType.T_NOT_EQUAL || type == TokenType.T_LESS_EQUAL ||
                type == TokenType.T_GREATER_EQUAL;
    }

    public static boolean isTokenAdditive(TokenType type) {
        return type == TokenType.T_PLUS || type == TokenType.T_MINUS;
    }

    public static boolean isTokenMultiplicative(TokenType type) {
        return type == TokenType.T_MULTIPLICATION || type == TokenType.T_DIVISION;
    }

    public static boolean isTokenIdentifierManipulating(TokenType type) {
        return type == TokenType.T_L_BRACKET || type == TokenType.T_L_S_BRACKET || type == TokenType.T_DOT;
    }
}
