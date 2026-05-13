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
    public static boolean isCorrectBlockBeginning(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_L_C_BRACKET) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected '{' after function parameters. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectBlockEnding(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_R_C_BRACKET) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected '}' at the end of the block. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectConditionBeginning(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_L_BRACKET) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected '(' to start condition after keyword. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectConditionEnding(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_R_BRACKET) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected ')' at the end of the condition. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectConditionIndexEnding(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_R_S_BRACKET) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected ']' at the end of the indexing. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectIdentifier(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_IDENTIFIER) {
            errorHandler.addError(new NotIdentifierError(filename, position,
                    "Expected identifier as method name. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectParametersBeginning(Token lastToken, ErrorHandler errorHandler,
                                                       String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_L_BRACKET) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected '(' after function identifier name. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectParametersEnding(Token lastToken, ErrorHandler errorHandler,
                                                    String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_R_BRACKET) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected ')' after function identifier name. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectParametersSeparator(Token lastToken, ErrorHandler errorHandler,
                                                       String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_R_BRACKET) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected ',' between parameters. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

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

    public static boolean isCorrectCollectionBeginning(Token lastToken, ErrorHandler errorHandler,
                                                       String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_LESS) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected '<' after collection name. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectCollectionEnding(Token lastToken, ErrorHandler errorHandler,
                                                    String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_GREATER) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected '>' to close type definition. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectCollectionCommaOrGreater(Token lastToken, ErrorHandler errorHandler,
                                                            String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position, "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_COMMA) {
            if (type != TokenType.T_GREATER) {
                errorHandler.addError(new CollectionConstructionError(filename, position,
                        "Expected ',' to separate types in collection. Found: '" + value + "'."));
                return false;
            }
        }
        return true;
    }

    public static boolean isCorrectCollectionComma(Token lastToken, ErrorHandler errorHandler,
                                                   String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position, "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_COMMA) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected ',' to separate types in collection. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectCollectionCommaOrBracket(Token lastToken, ErrorHandler errorHandler,
            String filename, char collectionEnding) {
        TokenType collectionType = switch (collectionEnding) {
            case ')' -> TokenType.T_R_BRACKET;
            case ']' -> TokenType.T_R_S_BRACKET;
            case '}' ->  TokenType.T_R_C_BRACKET;
            case '>' -> TokenType.T_GREATER_EQUAL;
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

    public static boolean isCorrectColon(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_COLON) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected ':' as a separator between key and value in Dict. Found: '" + value +
                                "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectInKeywordToken(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_IN) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected 'in' keyword in forEach syntax. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectSemicolon(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_SEMICOLON) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected ';' at the end of statement. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectAssignment(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_ASSIGNMENT) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected '=' as assignment. Found: '" + value + "'."));
            return false;
        }
        return true;
    }

    public static boolean isCorrectSelectLinq(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return false;
        }
        else if (type != TokenType.T_SELECT) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected 'select' at Linq query. Found: '" + value + "'."));
            return false;
        }
        return true;
    }
}
