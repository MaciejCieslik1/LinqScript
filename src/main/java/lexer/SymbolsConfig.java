package lexer;

import java.util.Map;

import static java.util.Map.entry;

public class SymbolsConfig {
    public static final Map<String, TokenType> SYMBOLS = Map.ofEntries(
            entry("+", TokenType.T_PLUS),
            entry("-", TokenType.T_MINUS),
            entry("*", TokenType.T_MULTIPLICATION),
            entry("/", TokenType.T_DIVISION),
            entry(";", TokenType.T_SEMICOLON),
            entry(":", TokenType.T_COLON),
            entry(",", TokenType.T_COMMA),
            entry(".", TokenType.T_DOT),
            entry("(", TokenType.T_L_BRACKET),
            entry(")", TokenType.T_R_BRACKET),
            entry("[", TokenType.T_L_S_BRACKET),
            entry("]", TokenType.T_R_S_BRACKET),
            entry("{", TokenType.T_L_C_BRACKET),
            entry("}", TokenType.T_R_C_BRACKET),
            entry("//", TokenType.T_COMMENT),
            entry("=", TokenType.T_ASSIGNMENT),
            entry("==", TokenType.T_EQUAL),
            entry("!=", TokenType.T_NOT_EQUAL),
            entry("<", TokenType.T_LESS),
            entry(">", TokenType.T_GREATER),
            entry("<=", TokenType.T_LESS_EQUAL),
            entry(">=", TokenType.T_GREATER_EQUAL)
    );
}
