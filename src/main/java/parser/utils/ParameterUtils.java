package parser.utils;

import lexer.Token;
import lexer.TokenType;
import parser.ErrorHandler;
import parser.exceptions.CollectionConstructionError;
import parser.exceptions.EOFError;
import source_reader.Position;

public class ParameterUtils {
    public static boolean isCorrectParametersBeginning(Token lastToken, ErrorHandler errorHandler,
           String filename) {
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
                    "Expected '(' after function identifier name. Found: '" + value + "'."));
            return true;
        }
        return false;
    }

    public static boolean isCorrectParametersEnding(Token lastToken, ErrorHandler errorHandler,
           String filename) {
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
                    "Expected ')' after function identifier name. Found: '" + value + "'."));
            return true;
        }
        return false;
    }

    public static boolean isCorrectParametersSeparator(Token lastToken, ErrorHandler errorHandler,
            String filename) {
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
                    "Expected ',' between parameters. Found: '" + value + "'."));
            return true;
        }
        return false;
    }
}
