package parser;

import lexer.Lexer;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.LexicalError;
import lombok.Getter;
import parser.exceptions.*;
import parser.nodes.BlockNode;
import parser.nodes.FunctionDefinitionNode;
import parser.nodes.ParameterNode;
import parser.nodes.ProgramNode;
import parser.nodes.expression_nodes.*;
import parser.nodes.expression_nodes.operators.AdditiveOperator;
import parser.nodes.expression_nodes.operators.LogicalOperator;
import parser.nodes.expression_nodes.operators.MultiplicativeOperator;
import parser.nodes.expression_nodes.operators.RelationalOperator;
import parser.nodes.literal_nodes.*;
import parser.nodes.literal_nodes.complex.DictNode;
import parser.nodes.literal_nodes.complex.ListNode;
import parser.nodes.literal_nodes.complex.TupleNode;
import parser.nodes.statements_nodes.*;
import parser.nodes.type_nodes.*;
import parser.utils.*;
import source_reader.Position;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.util.*;

@Getter
public class Parser {
    private final String filename;
    private final Lexer lexer;
    private final ErrorHandler errorHandler;
    private Token lastToken;
    private boolean isParsingTuple;

    public Parser(String filename, Lexer lexer, ErrorHandler errorHandler) throws IOException,
            SourceReaderError, LexicalError {
        this.filename = filename;
        this.lexer = lexer;
        this.errorHandler = errorHandler;
        this.lastToken = lexer.nextToken();
        while (this.lastToken.type() == TokenType.T_COMMENT) {
            this.lastToken = lexer.nextToken();
        }
        this.isParsingTuple = false;
    }

    public ProgramNode parse() throws IOException, SourceReaderError, LexicalError,
            ErrorHandlerError {
        List<FunctionDefinitionNode> functions = new ArrayList<>();
        Optional<FunctionDefinitionNode> function;

        while (lastToken.type() != TokenType.T_EOF) {
            function = tryParseFunctionDefinition();

            if (function.isPresent()) {
                functions.add(function.get());
            }
        }

        if (errorHandler.getErrors().isEmpty()) {
            return new ProgramNode(functions);
        }

        throw new ErrorHandlerError(filename, errorHandler);
    }

    private Optional<FunctionDefinitionNode> tryParseFunctionDefinition() throws IOException,
            SourceReaderError, LexicalError {
        if (lastToken.type() != TokenType.T_FUNCTION) {
            if (errorHandler.getErrors().isEmpty()) {
                errorHandler.addError(new MissingOperandError(filename, lastToken.position(),
                    "Missing 'func' keyword in function definition. Found: '" + lastToken.value() + "'"));
            }
            consumeToken();
            return Optional.empty();
        }
        Position position = lastToken.position();
        consumeToken();

        TypeNode typeNode = parseTypeNode();
        if (typeNode == null) {
            return Optional.empty();
        }

        IdentifierNode identifierNode = parseIdentifierNode();
        if (identifierNode == null) {
            return Optional.empty();
        }

        List<ParameterNode> parameterNodes = parseParameterNodes();
        if (parameterNodes == null) {
            return Optional.empty();
        }

        BlockNode blockNode = parseBlockNode();
        if (blockNode == null) {
            return Optional.empty();
        }
        return Optional.of(new FunctionDefinitionNode(position, typeNode, identifierNode, parameterNodes,
            blockNode));
    }

    private void consumeToken() throws LexicalError, SourceReaderError, IOException {
        lastToken = lexer.nextToken();

        while (lastToken.type() == TokenType.T_COMMENT) {
            lastToken = lexer.nextToken();
        }
    }

    private TypeNode parseTypeNode() throws LexicalError, SourceReaderError, IOException {
        TokenType type = lastToken.type();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, lastToken.position(),
                "Unexpected end of file"));
            return null;
        }

        PrimaryTypeNode primitiveTypeNode = findPrimitiveTypeNode(type);
        if (primitiveTypeNode.getName() != null) {
            return primitiveTypeNode;
        }

        TypeNode complexTypeNode = findComplexTypeNode(type);
        if (complexTypeNode != null) {
            return complexTypeNode;
        }

        errorHandler.addError(new NotTypeError(filename, lastToken.position(),
            "Expected type but found other token. Found: '" + lastToken.value() + "'."));
        return null;
    }

    private PrimaryTypeNode findPrimitiveTypeNode(TokenType type) throws LexicalError, SourceReaderError,
            IOException {
        Position position = lastToken.position();
        String typeName = switch (type) {
            case T_INT -> "int";
            case T_FLOAT -> "float";
            case T_CHAR -> "char";
            case T_BOOL -> "bool";
            case T_VOID -> "void";
            case T_FUNCID -> "funcid";
            case T_STRING -> "String";
            default -> null;
        };
        if (typeName != null) {
            consumeToken();
        }

        return new PrimaryTypeNode(position, typeName);
    }

    private TypeNode findComplexTypeNode(TokenType type) throws LexicalError, SourceReaderError, IOException {
        consumeToken();

        TypeNode typeNode =  switch (type) {
            case T_LIST -> parseListTypeNode();
            case T_TUPLE -> parseTupleTypeNode();
            case T_DICT -> parseDictTypeNode();
            default -> null;
        };
        consumeToken();
        return typeNode;
    }

    private ListTypeNode parseListTypeNode() throws LexicalError, SourceReaderError, IOException {
        if (!Utils.isCorrectToken(TokenType.T_LESS, "<", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        TypeNode typeNode = parseTypeNode();
        if (typeNode == null) {return null;}

        if (!Utils.isCorrectToken(TokenType.T_GREATER, ">", lastToken, errorHandler, filename)) {
            return null;
        }

        return new ListTypeNode(lastToken.position(), typeNode);
    }

    private TupleTypeNode parseTupleTypeNode() throws LexicalError, SourceReaderError, IOException {
        if (!Utils.isCorrectToken(TokenType.T_LESS, "<", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        TypeNode typeNode;
        List<TypeNode> parsedTupleTypeNodes = new ArrayList<>();
        boolean wasComma = false;
        Position lastCommaPosition = lastToken.position();

        while (lastToken.type() != TokenType.T_GREATER ) {
            typeNode = parseTypeNode();
            if (typeNode == null) {return null;}
            parsedTupleTypeNodes.add(typeNode);

            if (!Utils.isCorrectCollectionCommaOrBracket(lastToken, errorHandler, filename, '>')) {
                return null;
            }
            if (lastToken.type() == TokenType.T_COMMA) {
                wasComma = true;
                lastCommaPosition = lastToken.position();
                consumeToken();
            }
            else {
                wasComma = false;
            }
        }
        if (wasComma) {
            errorHandler.addError(new CollectionConstructionError(filename, lastCommaPosition,
                    "Additional, wrong comma at the end of collection"));
            return null;
        }
        return new TupleTypeNode(lastToken.position(), parsedTupleTypeNodes);
    }

    private DictTypeNode parseDictTypeNode() throws LexicalError, SourceReaderError, IOException {
        if (!Utils.isCorrectToken(TokenType.T_LESS, "<", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        TypeNode parsedKeyTypeNode;
        TypeNode parsedValueTypeNode;

        parsedKeyTypeNode = parseTypeNode();
        if (parsedKeyTypeNode == null) {return null;}
        if (!Utils.isCorrectToken(TokenType.T_COMMA, ",", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        parsedValueTypeNode = parseTypeNode();
        if (parsedValueTypeNode == null) {return null;}

        if (!Utils.isCorrectToken(TokenType.T_GREATER, ">", lastToken, errorHandler, filename)) {
            return null;
        }

        return new DictTypeNode(lastToken.position(), parsedKeyTypeNode, parsedValueTypeNode);
    }

    private IdentifierNode parseIdentifierNode() throws LexicalError, SourceReaderError, IOException {
        if (lastToken.type() != TokenType.T_IDENTIFIER) {
            errorHandler.addError(new NotIdentifierError(filename, lastToken.position(),
                "Missing function identifier in function definition. Found: '" + lastToken.value() +
                    "'"));
            return null;
        }
        IdentifierNode identifierNode = new IdentifierNode(lastToken.position(), String.valueOf(lastToken.value()));
        consumeToken();

        return identifierNode;
    }

    private List<ParameterNode> parseParameterNodes() throws LexicalError, SourceReaderError, IOException {
        if (!Utils.isCorrectToken(TokenType.T_L_BRACKET, "(", lastToken, errorHandler, filename)) {
            return null;
        }

        consumeToken();

        IdentifierNode parameterIdentifier;
        ParameterNode parameterNode;
        TypeNode typeNode;
        List<ParameterNode> parsedParameters = new ArrayList<>();
        Position position;

        while (lastToken.type() != TokenType.T_R_BRACKET) {
            typeNode = parseTypeNode();
            if (typeNode == null) {return null;}
            position = lastToken.position();

            parameterIdentifier = parseIdentifierNode();
            if (parameterIdentifier == null) {return null;}

            parameterNode = new ParameterNode(position, typeNode, parameterIdentifier);
            parsedParameters.add(parameterNode);

            if (!Utils.isCorrectCollectionCommaOrBracket(lastToken, errorHandler, filename, ')')) {
                return null;
            }

            if (lastToken.type() == TokenType.T_COMMA) {
                consumeToken();
            }
        }
        consumeToken();

        return parsedParameters;
    }

    private BlockNode parseBlockNode() throws LexicalError, SourceReaderError, IOException {
        if (!Utils.isCorrectToken(TokenType.T_L_C_BRACKET, "{", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        List<StatementNode> statementNodes = new ArrayList<>();
        Optional<StatementNode> statementNodeOpt;

        while (lastToken.type() != TokenType.T_R_C_BRACKET && lastToken.type() != TokenType.T_EOF) {
            statementNodeOpt = tryParseStatement();
            if (statementNodeOpt.isPresent()) {
                statementNodes.add(statementNodeOpt.get());
            }
            else {
                skipToNextStatement();
                errorHandler.setShouldAddError(true);
            }
        }

        if (lastToken.type() != TokenType.T_R_C_BRACKET) {
            errorHandler.addError(new MissingOperandError(filename, lastToken.position(),
                "Expected '}' at the end of the block."));
            return null;
        }

        Position position = lastToken.position();
        consumeToken();

        return new BlockNode(position, statementNodes);
    }

    private void skipToNextStatement() throws LexicalError, SourceReaderError, IOException {
        consumeToken();

        while (lastToken.type() != TokenType.T_SEMICOLON && lastToken.type() != TokenType.T_R_C_BRACKET &&
                lastToken.type() != TokenType.T_EOF) {
            consumeToken();
        }
        if (lastToken.type() != TokenType.T_EOF) {
            errorHandler.addError(new MissingElseStatementError(filename, lastToken.position(),
                "Unexpected end of file."));
        }
    }

    private Optional<StatementNode> tryParseStatement() throws LexicalError, SourceReaderError, IOException {
        ParseFunction[] functions = {
            this::tryParseIfStatement,
            this::tryParseWhileStatement,
            this::tryParseForEachStatement,
            this::tryParseReturnStatement,
            this::tryParseAssignment,
            this::tryParseDeclaration
        };

        for (ParseFunction function : functions) {
            Optional<StatementNode> result = function.call();
            if (result.isPresent()) {
                return result;
            }
        }

        errorHandler.addError(new UnexpectedTokenError(
                filename,
                lastToken.position(),
                "Statement expected. Found: '" + lastToken.value() + "'"
        ));

        return Optional.empty();
    }

    private Optional<StatementNode> tryParseIfStatement() throws LexicalError, SourceReaderError, IOException {
        if (lastToken.type() != TokenType.T_IF) { return Optional.empty(); }
        Position position = lastToken.position();
        consumeToken();

        ExpressionNode ifConditionNode = parseCondition();
        if (ifConditionNode == null) {return Optional.empty();}

        BlockNode ifBlockNode = parseBlockNode();
        if (ifBlockNode == null) {return Optional.empty();}

        List<ExpressionNode> elifConditionNodes = new ArrayList<>();
        ExpressionNode elifConditionNode;
        List<BlockNode> elifBlockNodes = new ArrayList<>();
        BlockNode elifBlockNode;
        BlockNode elseBlockNode = new BlockNode(null, List.of());

        if (lastToken.type() == TokenType.T_ELIF) {
            while (lastToken.type() == TokenType.T_ELIF) {
                consumeToken();

                elifConditionNode = parseCondition();
                if (elifConditionNode == null) {
                    return Optional.empty();
                }
                elifConditionNodes.add(elifConditionNode);

                elifBlockNode = parseBlockNode();
                if (elifBlockNode == null) {
                    return Optional.empty();
                }
                elifBlockNodes.add(elifBlockNode);
            }

            if (lastToken.type() == TokenType.T_ELSE) {
                consumeToken();
                elseBlockNode = parseBlockNode();
                if (elseBlockNode == null) {return Optional.empty();}
            }
        }

        return Optional.of(new IfStatementNode(position, ifConditionNode, ifBlockNode, elifConditionNodes,
                elifBlockNodes, elseBlockNode));
    }

    private ExpressionNode parseCondition() throws LexicalError, SourceReaderError, IOException {
        if (!Utils.isCorrectToken(TokenType.T_L_BRACKET, "(", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        ExpressionNode conditionNode = parseConditionBody();
        if (conditionNode == null) {return null;}

        if (!Utils.isCorrectToken(TokenType.T_R_BRACKET, ")", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        return conditionNode;
    }

    private ExpressionNode parseConditionBody() throws LexicalError, SourceReaderError, IOException {
        if (lastToken.type() == TokenType.T_FROM) {
            return parseLinqQuery();
        }
        return parseLogicalOr();
    }

    private ExpressionNode parseLinqQuery() throws LexicalError, SourceReaderError, IOException {
        Position position = lastToken.position();
        consumeToken();

        IdentifierNode aliasNode = parseIdentifierNode();
        if (aliasNode == null) return null;

        IdentifierNode secondAliasNode = null;
        if (lastToken.type() == TokenType.T_COMMA) {
            consumeToken();
            secondAliasNode = parseIdentifierNode();
        }

        if (!Utils.isCorrectToken(TokenType.T_IN, "in", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        ExpressionNode dataSourceNode = parseLogicalOr();
        if (dataSourceNode == null) {return null;}

        ExpressionNode whereClauseNode = null;
        if (lastToken.type() == TokenType.T_WHERE) {
            consumeToken();
            whereClauseNode = parseLogicalOr();
        }

        ExpressionNode orderByClauseNode = null;
        boolean ascending = true;
        if (lastToken.type() == TokenType.T_ORDER_BY) {
            Position orderByPosition = lastToken.position();
            consumeToken();

            ExpressionNode orderByColumn = parseLogicalOr();

            if (lastToken.type() == TokenType.T_DESC) {
                ascending = false;
                consumeToken();
            }
            else if (lastToken.type() == TokenType.T_ASC) {
                consumeToken();
            }

            if (!(orderByColumn instanceof IdentifierNode identifierColumn)) {
                errorHandler.addError(new UnexpectedTokenError(filename, orderByPosition,
                        "OrderBy column must be an identifier."));
                return null;
            }
            orderByClauseNode = new OrderByNode(orderByPosition, identifierColumn, ascending);
        }

        IntLitNode takeNode = checkTakeOption();

        if (!Utils.isCorrectToken(TokenType.T_SELECT, "select", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();
        ExpressionNode selectResult = parseSelectBody();


        return new LinqQueryNode(position, aliasNode, secondAliasNode, dataSourceNode, whereClauseNode,
            orderByClauseNode, ascending, takeNode, selectResult);
    }

    private IntLitNode checkTakeOption() throws LexicalError, SourceReaderError, IOException {
        Integer takeValue = null;
        Position takePosition = lastToken.position();
        if (lastToken.type() == TokenType.T_TAKE) {
            consumeToken();

            if (lastToken.type() == TokenType.T_INT_LIT) {
                takeValue = (Integer) lastToken.value();
                consumeToken();
            }
            else {
                errorHandler.addError(new InvalidTokenError(filename, lastToken.position(),
                    "Expected integer literal after 'take' keyword in Linq query. Found: '" +
                            lastToken.value() + "'"));
            }
        }

        return takeValue != null ? new IntLitNode(takePosition, takeValue) : null;
    }

    private ExpressionNode parseSelectBody() throws LexicalError, SourceReaderError, IOException {
        Position position = lastToken.position();
        TokenType type = lastToken.type();

        if (Utils.isTokenAggregateFunction(type)) {

            consumeToken();

            if (!Utils.isCorrectToken(TokenType.T_L_BRACKET, "(", lastToken, errorHandler, filename)) {return null;}
            consumeToken();

            IdentifierNode aggregateColumnNode = null;
            if (type != TokenType.T_COUNT) {
                aggregateColumnNode = parseIdentifierNode();
            }

            if (!Utils.isCorrectToken(TokenType.T_R_BRACKET, ")", lastToken, errorHandler, filename)) {
                return null;
            }
            consumeToken();

            return new AggregateFunctionNode(position, type, aggregateColumnNode);
        }

        List<ExpressionNode> expressions = new ArrayList<>();
        expressions.add(parseLogicalOr());

        while (lastToken.type() == TokenType.T_COMMA) {
            consumeToken();
            expressions.add(parseLogicalOr());
        }

        return new ExpressionListNode(position, expressions);
    }

    private ExpressionNode parseLogicalOr() throws LexicalError, SourceReaderError, IOException {
        ExpressionNode leftNode = parseLogicalAnd();

        while (lastToken.type() == TokenType.T_OR) {
            Position position = lastToken.position();
            consumeToken();

            ExpressionNode rightNode = parseLogicalAnd();
            leftNode = new LogicalExpressionNode(position, leftNode, rightNode, LogicalOperator.OR);
        }
        return leftNode;
    }

    private ExpressionNode parseLogicalAnd() throws LexicalError, SourceReaderError, IOException {
        ExpressionNode leftNode = parseRelational();

        while (lastToken.type() == TokenType.T_AND) {
            Position position = lastToken.position();
            consumeToken();

            ExpressionNode rightNode = parseRelational();
            leftNode = new LogicalExpressionNode(position, leftNode, rightNode, LogicalOperator.AND);
        }
        return leftNode;
    }

    private ExpressionNode parseRelational() throws LexicalError, SourceReaderError, IOException {
        ExpressionNode leftNode = parseAdditive();

        while (Utils.isTokenRelational(lastToken.type()) && !isParsingTuple) {
            Position position = lastToken.position();
            RelationalOperator operator = Utils.mapToRelationalOperator(lastToken.type());
            if (operator == null) {
                errorHandler.addError(new InvalidRelationalOperatorError(filename, lastToken.position(),
                    "Expected relational operator but invalid symbol occurred. Found: '" +
                            lastToken.value() + "'"));
            }
            consumeToken();

            ExpressionNode rightNode = parseAdditive();
            leftNode = new RelationalExpressionNode(position, leftNode, rightNode, operator);
        }
        return leftNode;
    }

    private ExpressionNode parseAdditive() throws LexicalError, SourceReaderError, IOException {
        ExpressionNode leftNode = parseMultiplicative();

        while (Utils.isTokenAdditive(lastToken.type())) {
            Position position = lastToken.position();
            AdditiveOperator operator = (lastToken.type() == TokenType.T_PLUS) ?
                    AdditiveOperator.PLUS : AdditiveOperator.MINUS;
            consumeToken();

            ExpressionNode rightNode = parseMultiplicative();
            leftNode = new AdditiveExpressionNode(position, leftNode, rightNode, operator);
        }
        return leftNode;
    }

    private ExpressionNode parseMultiplicative() throws LexicalError, SourceReaderError, IOException {
        ExpressionNode leftNode = parseUnary();

        while (Utils.isTokenMultiplicative(lastToken.type())) {
            Position position = lastToken.position();
            MultiplicativeOperator operator = (lastToken.type() == TokenType.T_MULTIPLICATION) ?
                    MultiplicativeOperator.MULTIPLICATION : MultiplicativeOperator.DIVISION;
            consumeToken();

            ExpressionNode rightNode = parseUnary();
            leftNode = new MultiplicativeExpressionNode(position, leftNode, rightNode, operator);
        }
        return leftNode;
    }

    private ExpressionNode parseUnary() throws LexicalError, SourceReaderError, IOException {
        if (lastToken.type() == TokenType.T_MINUS) {
            Position position = lastToken.position();
            consumeToken();

            ExpressionNode operand = parseUnary();

            return new UnaryExpressionNode(position, operand);
        }

        return parsePrimary();
    }

    private ExpressionNode parsePrimary() throws LexicalError, SourceReaderError, IOException {
        TokenType type = lastToken.type();
        Position position = lastToken.position();

        switch (type) {
            case T_L_BRACKET:
                consumeToken();
                ExpressionNode node = parseConditionBody();
                if (lastToken.type() != TokenType.T_R_BRACKET) {
                    errorHandler.addError(new MissingOperandError(filename, lastToken.position(),
                            "Expected ')'"));
                }
                consumeToken();
                return node;

            case T_L_S_BRACKET:
                return parseListLiteral();

            case T_LESS:
                return parseTupleLiteral();

            case T_L_C_BRACKET:
                return parseDictLiteral();

            case T_INT_LIT:
                int intValue = (int) lastToken.value();
                consumeToken();
                return new IntLitNode(position, intValue);

            case T_FLOAT_LIT:
                float floatValue = (float) lastToken.value();
                consumeToken();
                return new FloatLitNode(position, floatValue);

            case T_CHAR_LIT:
                char charValue = (char) lastToken.value();
                consumeToken();
                return new CharLitNode(position, charValue);

            case T_STRING_LIT:
                String stringValue = (String) lastToken.value();
                consumeToken();
                return new StringLitNode(position, stringValue);

            case T_BOOL_LIT_FALSE: case T_BOOL_LIT_TRUE:
                boolean boolValue = lastToken.type() == TokenType.T_BOOL_LIT_TRUE;
                consumeToken();
                return new BoolLitNode(position, boolValue);

            case T_IDENTIFIER:
                return parseIdentifierOrSuffixOperations();

            default:
                errorHandler.addError(new UnexpectedTokenError(filename, position,
                    "Expected literal, identifier or '('. Found: '" + lastToken.value() + "'"));
                return null;
        }
    }

    private ExpressionNode parseListLiteral() throws LexicalError, SourceReaderError, IOException {
        Position position = lastToken.position();
        consumeToken();

        List<ExpressionNode> argumentNodes = parseCollectionLiteral(TokenType.T_R_S_BRACKET, ']');
        if (argumentNodes == null) {return null;}
        consumeToken();

        return new ListNode(position, argumentNodes);
    }

    private List<ExpressionNode> parseCollectionLiteral(TokenType collectionEndingType, char collectionEnding) throws LexicalError, SourceReaderError, IOException {
        ExpressionNode argumentNode;
        List<ExpressionNode> argumentNodes = new ArrayList<>();
        boolean wasComma = false;
        Position lastCommaPosition = lastToken.position();

        while (lastToken.type() != collectionEndingType || argumentNodes.isEmpty()) {
            argumentNode = parseConditionBody();
            if (argumentNode == null) {return null;}
            argumentNodes.add(argumentNode);

            if (!Utils.isCorrectCollectionCommaOrBracket(lastToken, errorHandler, filename, collectionEnding)) {
                return null;
            }
            if (lastToken.type() == TokenType.T_COMMA) {
                wasComma = true;
                lastCommaPosition = lastToken.position();
                consumeToken();
            }
            else {
                wasComma = false;
            }
        }
        if (wasComma) {
            errorHandler.addError(new CollectionConstructionError(filename, lastCommaPosition,
                "Additional, wrong comma at the end of collection"));
            return null;
        }
        return argumentNodes;
    }

    private ExpressionNode parseTupleLiteral() throws LexicalError, SourceReaderError, IOException {
        isParsingTuple = true;
        Position position = lastToken.position();
        consumeToken();

        List<ExpressionNode> argumentNodes = parseCollectionLiteral(TokenType.T_GREATER, '>');
        if (argumentNodes == null) {return null;}
        consumeToken();

        isParsingTuple = false;
        return new TupleNode(position, argumentNodes);
    }

    private ExpressionNode parseDictLiteral() throws LexicalError, SourceReaderError, IOException {
        Position position = lastToken.position();
        consumeToken();

        ExpressionNode keyNode;
        ExpressionNode valueNode;
        List<ExpressionNode> keyNodes = new ArrayList<>();
        List<ExpressionNode> valueNodes = new ArrayList<>();
        boolean wasComma = false;
        Position lastCommaPosition = lastToken.position();

        while (lastToken.type() != TokenType.T_R_C_BRACKET) {
            keyNode = parseConditionBody();
            if (keyNode == null) {return null;}
            keyNodes.add(keyNode);

            if (!Utils.isCorrectToken(TokenType.T_COLON, ":", lastToken, errorHandler, filename)) {
                return null;
            }
            consumeToken();

            valueNode = parseConditionBody();
            if (valueNode == null) {return null;}
            valueNodes.add(valueNode);

            if (!Utils.isCorrectCollectionCommaOrBracket(lastToken, errorHandler, filename, '}')) {return null;}
            if (lastToken.type() == TokenType.T_COMMA) {
                wasComma = true;
                lastCommaPosition = lastToken.position();
                consumeToken();
            }
            else {
                wasComma = false;
            }
        }
        if (wasComma) {
            errorHandler.addError(new CollectionConstructionError(filename, lastCommaPosition,
                    "Additional, wrong comma at the end of collection"));
            return null;
        }
        consumeToken();

        return new DictNode(position, keyNodes, valueNodes);
    }

    private ExpressionNode parseIdentifierOrSuffixOperations() throws LexicalError, SourceReaderError,
            IOException {
        Position position = lastToken.position();
        String name = String.valueOf(lastToken.value());
        consumeToken();

        ExpressionNode identifierWithSuffixNode = new IdentifierNode(position, name);

        while (Utils.isTokenIdentifierManipulating(lastToken.type())) {
            if (lastToken.type() == TokenType.T_L_BRACKET) {
                identifierWithSuffixNode = parseFunctionCall(identifierWithSuffixNode);
            }
            else if (lastToken.type() == TokenType.T_L_S_BRACKET) {
                identifierWithSuffixNode = parseIndexOperator(identifierWithSuffixNode);
            }
            else {
                identifierWithSuffixNode = parseDotOperator(identifierWithSuffixNode);
            }
        }
        return identifierWithSuffixNode;
    }

    private ExpressionNode parseFunctionCall(ExpressionNode identifierNode) throws LexicalError,
            SourceReaderError, IOException {
        Position position = lastToken.position();
        consumeToken();

        List<ExpressionNode> argumentNodes = parseArgumentList();

        if (!Utils.isCorrectToken(TokenType.T_R_BRACKET ,")", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        return new FunctionCallNode(position, identifierNode, argumentNodes);
    }

    private List<ExpressionNode> parseArgumentList() throws LexicalError, SourceReaderError, IOException {
        List<ExpressionNode> argumentNodes = new ArrayList<>();

        if (lastToken.type() != TokenType.T_R_BRACKET) {
            argumentNodes.add(parseConditionBody());

            while (lastToken.type() == TokenType.T_COMMA) {
                consumeToken();
                argumentNodes.add(parseConditionBody());
            }
        }
        return argumentNodes;
    }

    private ExpressionNode parseIndexOperator(ExpressionNode identifierNode) throws LexicalError, SourceReaderError,
            IOException {
        Position position = lastToken.position();
        consumeToken();

        ExpressionNode index = parseConditionBody();

        if (!Utils.isCorrectToken(TokenType.T_R_S_BRACKET ,"]", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        return new IndexCallNode(position, identifierNode, index);
    }

    private ExpressionNode parseDotOperator(ExpressionNode identifierNode) throws LexicalError, SourceReaderError, IOException {
        consumeToken();
        Position position = lastToken.position();

        IdentifierNode method = parseIdentifierNode();

        if (!Utils.isCorrectToken(TokenType.T_L_BRACKET ,"(", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        List<ExpressionNode> argumentNodes = parseArgumentList();

        if (!Utils.isCorrectToken(TokenType.T_R_BRACKET ,")", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        return new MethodCallNode(position, identifierNode, method, argumentNodes);
    }

    private Optional<StatementNode> tryParseWhileStatement() throws LexicalError, SourceReaderError, IOException {
        if (lastToken.type() != TokenType.T_WHILE) { return Optional.empty(); }
        Position position = lastToken.position();
        consumeToken();

        ExpressionNode conditionNode = parseConditionBody();
        if (conditionNode == null) {return Optional.empty();}

        BlockNode blockNode = parseBlockNode();
        if (blockNode == null) {return Optional.empty();}

        return Optional.of(new WhileStatementNode(position, conditionNode, blockNode));
    }

    private Optional<StatementNode> tryParseForEachStatement() throws LexicalError, SourceReaderError, IOException {
        if (lastToken.type() != TokenType.T_FOREACH) { return Optional.empty(); }
        Position position = lastToken.position();
        consumeToken();

        if(!Utils.isCorrectToken(TokenType.T_L_BRACKET ,"(", lastToken, errorHandler, filename)) {
            return Optional.empty();
        }
        consumeToken();

        TypeNode typeNode = parseTypeNode();
        if (typeNode == null) {return Optional.empty();}

        IdentifierNode identifierNode = parseIdentifierNode();
        if (identifierNode == null) {return Optional.empty();}

        if(!Utils.isCorrectToken(TokenType.T_IN ,"in", lastToken, errorHandler, filename)) {return Optional.empty();}
        consumeToken();

        ExpressionNode expressionNode = parseConditionBody();
        if (expressionNode == null) {return Optional.empty();}

        if(!Utils.isCorrectToken(TokenType.T_R_BRACKET, ")", lastToken, errorHandler, filename)) {
            return Optional.empty();
        }
        consumeToken();

        BlockNode blockNode = parseBlockNode();
        if (blockNode == null) {return Optional.empty();}

        return Optional.of(new ForEachStatementNode(position, typeNode, identifierNode, expressionNode, blockNode));
    }

    private Optional<StatementNode> tryParseReturnStatement() throws LexicalError, SourceReaderError, IOException {
        if (lastToken.type() != TokenType.T_RETURN) { return Optional.empty(); }
        Position position = lastToken.position();
        consumeToken();

        if (lastToken.type() == TokenType.T_SEMICOLON) {
            consumeToken();
            return Optional.of(new ReturnStatementNode(position, null));
        }

        ExpressionNode expressionNode = parseConditionBody();
        if (expressionNode == null) {return Optional.empty();}

        if (!Utils.isCorrectToken(TokenType.T_SEMICOLON, ";", lastToken, errorHandler, filename)) {
            return Optional.empty();
        }
        consumeToken();

        return Optional.of(new ReturnStatementNode(position, expressionNode));
    }

    private Optional<StatementNode> tryParseAssignment() throws LexicalError, SourceReaderError, IOException {
        if (lastToken.type() != TokenType.T_IDENTIFIER) { return Optional.empty(); }
        Position position = lastToken.position();

        ExpressionNode leftNode = parseIdentifierOrSuffixOperations();
        if (leftNode == null) {return Optional.empty();}

        if (lastToken.type() == TokenType.T_SEMICOLON) {
            consumeToken();

            if (leftNode instanceof FunctionCallNode call) {
                return Optional.of(new FunctionCallStatementNode(position, call));
            }
            else if (leftNode instanceof MethodCallNode methodCall) {
                return Optional.of(new MethodCallStatementNode(position, methodCall));
            }
            else {
                errorHandler.addError(new UnexpectedTokenError(filename, position,
                        "Only function or method calls can be used as standalone statements."));
                return Optional.empty();
            }
        }

        ExpressionNode rightNode = extractRightSide();
        if (rightNode == null) {return Optional.empty();}

        return Optional.of(new AssignmentNode(position, leftNode, rightNode));
    }

    private Optional<StatementNode> tryParseDeclaration() throws LexicalError, SourceReaderError, IOException {
        if (!isTokenAType()) { return Optional.empty(); }
        Position position = lastToken.position();

        TypeNode typeNode = parseTypeNode();
        if (typeNode == null) {return Optional.empty();}

        IdentifierNode identifierNode = parseIdentifierNode();
        if (identifierNode == null) {return Optional.empty();}

        ExpressionNode rightNode = extractRightSide();
        if (rightNode == null) {return Optional.empty();}

        return Optional.of(new VariableDeclarationNode(position, typeNode, identifierNode, rightNode));
    }

    private boolean isTokenAType() {
        return (lastToken.type() == TokenType.T_INT || lastToken.type() == TokenType.T_FLOAT ||
            lastToken.type() == TokenType.T_BOOL || lastToken.type() == TokenType.T_CHAR ||
            lastToken.type() == TokenType.T_FUNCID || lastToken.type() == TokenType.T_STRING ||
            lastToken.type() == TokenType.T_LIST || lastToken.type() == TokenType.T_DICT ||
            lastToken.type() == TokenType.T_TUPLE);
    }

    private ExpressionNode extractRightSide() throws LexicalError, SourceReaderError, IOException {
        if (!Utils.isCorrectToken(TokenType.T_ASSIGNMENT ,"=", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        ExpressionNode rightNode = parseConditionBody();
        if (rightNode == null) return null;
        if (!Utils.isCorrectToken(TokenType.T_SEMICOLON, ";", lastToken, errorHandler, filename)) {
            return null;
        }
        consumeToken();

        return rightNode;
    }
}