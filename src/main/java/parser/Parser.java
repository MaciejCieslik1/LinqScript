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
import parser.nodes.expression_nodes.IdentifierNode;
import parser.nodes.type_nodes.*;
import parser.types.*;
import parser.utils.ParameterUtils;
import parser.utils.TypeUtils;
import source_reader.Position;
import source_reader.exceptions.SourceReaderError;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Getter
public class Parser {
    private final String filename;
    private final Lexer lexer;
    private final ErrorHandler errorHandler;
    private Token lastToken;


    public Parser(String filename, Lexer lexer, ErrorHandler errorHandler) throws IOException,
            SourceReaderError, LexicalError {
        this.filename = filename;
        this.lexer = lexer;
        this.errorHandler = errorHandler;
        this.lastToken = lexer.nextToken();
    }

    public ProgramNode parse() throws IOException, SourceReaderError, LexicalError, ParserError,
            ErrorHandlerError {
        List<FunctionDefinitionNode> functions = new ArrayList<>();

        while (lastToken.type() != TokenType.T_EOF) {
            Optional<FunctionDefinitionNode> function = tryParseFunctionDefinition();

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
            errorHandler.addError(new MissingOperandError(filename, lastToken.position(),
                "Missing 'func' keyword in function definition. Found: '" + lastToken.value() + "'"));
            return Optional.empty();
        }
        consumeToken();

        TypeNode typeNode = parseTypeNode();
        if (typeNode == null) {
            return Optional.empty();
        }
        consumeToken();

        IdentifierNode identifierNode = parseIdentifierNode();
        if (identifierNode == null) {
            return Optional.empty();
        }
        consumeToken();

        List<ParameterNode> parameterNodes = parseParameterNodes();
        if (parameterNodes == null) {
            return Optional.empty();
        }
        consumeToken();

        BlockNode blockNode = parseBlockNode();
        if (blockNode == null) {
            return Optional.empty();
        }
        consumeToken();

    }

    private void consumeToken() throws LexicalError, SourceReaderError, IOException {
        lastToken = lexer.nextToken();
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
        String typeName = switch (type) {
            case T_INT -> "int";
            case T_FLOAT -> "float";
            case T_CHAR -> "char";
            case T_BOOL -> "bool";
            case T_VOID -> "void";
            case T_FUNCID -> "funcid";
            default -> null;
        };
        consumeToken();

        return new PrimaryTypeNode(lastToken.position(), typeName);
    }

    private TypeNode findComplexTypeNode(TokenType type) throws LexicalError, SourceReaderError, IOException {
        return switch (type) {
            case T_STRING -> parseStringTypeNode();
            case T_LIST -> parseListTypeNode();
            case T_TUPLE -> parseTupleTypeNode();
            case T_DICT -> parseDictTypeNode();
            default -> null;
        };
    }

    private TypeNode parseStringTypeNode() throws LexicalError, SourceReaderError, IOException {
        consumeToken();
        return new PrimaryTypeNode(lastToken.position(), "String");
    }

    private ListTypeNode parseListTypeNode() throws LexicalError, SourceReaderError, IOException {
        consumeToken();
        if (TypeUtils.isCorrectCollectionBeginning(lastToken, errorHandler, filename)) {return null;}

        consumeToken();
        TypeNode typeNode = parseTypeNode();
        if (typeNode == null) {return null;}

        consumeToken();
        if (TypeUtils.isCorrectCollectionEnding(lastToken, errorHandler, filename)) {return null;}

        consumeToken();
        return new ListTypeNode(lastToken.position(), typeNode);
    }

    private TupleTypeNode parseTupleTypeNode() throws LexicalError, SourceReaderError, IOException {
        consumeToken();
        if (TypeUtils.isCorrectCollectionBeginning(lastToken, errorHandler, filename)) {return null;}

        TypeNode typeNode;
        List<TypeNode> parsedTupleTypeNodes = new ArrayList<>();

        consumeToken();
        while (lastToken.type() != TokenType.T_GREATER) {
            typeNode = parseTypeNode();
            if (typeNode == null) {return null;}
            parsedTupleTypeNodes.add(typeNode);
            consumeToken();

            if (!TypeUtils.isCorrectCollectionCommaOrGreater(lastToken, errorHandler, filename)) {return null;}
            consumeToken();
        }

        return new TupleTypeNode(lastToken.position(), parsedTupleTypeNodes);
    }

    private DictTypeNode parseDictTypeNode() throws LexicalError, SourceReaderError, IOException {
        consumeToken();
        if (TypeUtils.isCorrectCollectionBeginning(lastToken, errorHandler, filename)) {return null;}

        TypeNode parsedKeyTypeNode;
        TypeNode parsedValueTypeNode;

        consumeToken();
        parsedKeyTypeNode = parseTypeNode();
        if (parsedKeyTypeNode == null) {return null;}

        consumeToken();
        if (!TypeUtils.isCorrectCollectionComma(lastToken, errorHandler, filename)) {return null;}

        consumeToken();
        parsedValueTypeNode = parseTypeNode();
        if (parsedValueTypeNode == null) {return null;}

        consumeToken();
        if (TypeUtils.isCorrectCollectionEnding(lastToken, errorHandler, filename)) {return null;}

        consumeToken();
        return new DictTypeNode(lastToken.position(), parsedKeyTypeNode, parsedValueTypeNode);
    }

    private IdentifierNode parseIdentifierNode() {
        if (lastToken.type() != TokenType.T_IDENTIFIER) {
            errorHandler.addError(new NotIdentifierError(filename, lastToken.position(),
                "Missing function identifier in function definition. Found: '" + lastToken.value() +
                    "'"));
            return null;
        }
        return new IdentifierNode(lastToken.position(), String.valueOf(lastToken.value()));
    }

    private List<ParameterNode> parseParameterNodes() throws LexicalError, SourceReaderError, IOException {
        consumeToken();
        if (ParameterUtils.isCorrectParametersBeginning(lastToken, errorHandler, filename)) {return null;}

        consumeToken();

        Optional<Type> parameterTypeOpt;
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
            consumeToken();

            parameterNode = new ParameterNode(position, typeNode, parameterIdentifier);
            parsedParameters.add(parameterNode);

            if (!ParameterUtils.isCorrectParametersSeparator(lastToken, errorHandler, filename)) {return null;}
            consumeToken();
        }

        return parsedParameters;
    }

    public BlockNode parseBlockNode() throws LexicalError, SourceReaderError, IOException {

    }
}
