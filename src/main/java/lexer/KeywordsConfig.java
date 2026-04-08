package lexer;

import java.util.Map;

import static java.util.Map.entry;

public class KeywordsConfig {
    public static final Map<String, TokenType> KEYWORDS = Map.ofEntries(
            entry("if", TokenType.T_IF),
            entry("elif", TokenType.T_ELIF),
            entry("else", TokenType.T_ELSE),
            entry("while", TokenType.T_WHILE),
            entry("forEach", TokenType.T_FOREACH),
            entry("in", TokenType.T_IN),
            entry("func", TokenType.T_FUNCTION),
            entry("return", TokenType.T_RETURN),
            entry("void", TokenType.T_VOID),
            entry("int", TokenType.T_INT),
            entry("float", TokenType.T_FLOAT),
            entry("bool", TokenType.T_BOOL),
            entry("char", TokenType.T_CHAR),
            entry("funcid", TokenType.T_FUNCID),
            entry("String", TokenType.T_STRING),
            entry("Tuple", TokenType.T_TUPLE),
            entry("List", TokenType.T_LIST),
            entry("Dict", TokenType.T_DICT),
            entry("true", TokenType.T_BOOL_LIT_TRUE),
            entry("false", TokenType.T_BOOL_LIT_FALSE),
            entry("and", TokenType.T_AND),
            entry("or", TokenType.T_OR),
            entry("from", TokenType.T_FROM),
            entry("select", TokenType.T_SELECT),
            entry("where", TokenType.T_WHERE),
            entry("orderBy", TokenType.T_ORDER_BY),
            entry("desc", TokenType.T_DESC),
            entry("asc", TokenType.T_ASC),
            entry("take", TokenType.T_TAKE),
            entry("count", TokenType.T_COUNT),
            entry("sum", TokenType.T_SUM),
            entry("max", TokenType.T_MAX),
            entry("min", TokenType.T_MIN)
    );
}
