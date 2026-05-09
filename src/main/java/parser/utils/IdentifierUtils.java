package parser.utils;

import lexer.Token;
import lexer.TokenType;
import parser.ErrorHandler;
import parser.exceptions.EOFError;
import parser.exceptions.NotIdentifierError;
import source_reader.Position;

public class IdentifierUtils {
    public static boolean isCorrectIdentifier(Token lastToken, ErrorHandler errorHandler, String filename) {
        TokenType type = lastToken.type();
        Position position = lastToken.position();
        Object value = lastToken.value();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, position,
                    "Unexpected end of file"));
            return true;
        }
        else if (type != TokenType.T_IDENTIFIER) {
            errorHandler.addError(new NotIdentifierError(filename, position,
                    "Expected identifier as method name. Found: '" + value + "'."));
            return true;
        }
        return false;
    }
}
