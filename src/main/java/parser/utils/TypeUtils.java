package parser.utils;

import lexer.Token;
import lexer.TokenType;
import parser.ErrorHandler;
import parser.exceptions.CollectionConstructionError;
import parser.exceptions.EOFError;
import source_reader.Position;

public class TypeUtils {
    public static boolean isCorrectCollectionBeginning(Token lastToken, ErrorHandler errorHandler,
            String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return true;
        }
        else if (type != TokenType.T_LESS) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                    "Expected '<' after collection name. Found: '" + value + "'."));
            return true;
        }
        return false;
    }

    public static boolean isCorrectCollectionEnding(Token lastToken, ErrorHandler errorHandler,
            String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return true;
        }
        else if (type != TokenType.T_GREATER) {
            errorHandler.addError(new CollectionConstructionError(filename, position,
                "Expected '>' to close type definition. Found: '" + value + "'."));
            return true;
        }
        return false;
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
}
