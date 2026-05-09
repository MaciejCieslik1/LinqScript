package parser.utils;

import lexer.Token;
import lexer.TokenType;
import parser.ErrorHandler;
import parser.exceptions.CollectionConstructionError;
import parser.exceptions.EOFError;
import source_reader.Position;

public class ConditionUtils {
    public static boolean isCorrectConditionBeginning(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return true;
        }
        else if (type != TokenType.T_L_BRACKET) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected '(' to start condition after keyword. Found: '" + value + "'."));
            return true;
        }
        return false;
    }

    public static boolean isCorrectConditionEnding(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return true;
        }
        else if (type != TokenType.T_R_BRACKET) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected ')' at the end of the condition. Found: '" + value + "'."));
            return true;
        }
        return false;
    }

    public static boolean isCorrectConditionIndexEnding(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return true;
        }
        else if (type != TokenType.T_R_BRACKET) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected ']' at the end of the indexing. Found: '" + value + "'."));
            return true;
        }
        return false;
    }
}
