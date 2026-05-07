package parser;

import lexer.Lexer;
import lexer.Token;
import lexer.TokenType;
import lexer.exceptions.LexicalError;
import lombok.Getter;
import parser.exceptions.*;
import parser.nodes.FunctionDefinitionNode;
import parser.nodes.ProgramNode;
import parser.types.*;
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
            else {
                throw new NoFunctionsInStreamError(filename, new Position(1, 1),
                        "No function declaration found in a input stream.");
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
            return Optional.empty();
        }
        consumeToken();

        Optional<Type> typeOpt = tryParseType();
    }

    private void consumeToken() throws LexicalError, SourceReaderError, IOException {
        lastToken = lexer.nextToken();
    }

    private Optional<Type> tryParseType() throws LexicalError, SourceReaderError, IOException {
        TokenType type = lastToken.type();

        if (type == TokenType.T_EOF) {
            errorHandler.addError(new EOFError(filename, lastToken.position(),
                    "Unexpected end of file"));
            return Optional.empty();
        }

        Type primitiveType = findPrimitiveType(type);
        if (primitiveType != null) {
            consumeToken();
            return Optional.of(primitiveType);
        }

        Type complexType = findComplexType(type);
        if (complexType != null) {
            return Optional.of(complexType);
        }

        errorHandler.addError(new NotTypeError(filename, lastToken.position(),
            "Expected type but found other token. Found: '" + lastToken.value() + "'."));
        return Optional.empty();
    }

    private Type findPrimitiveType(TokenType type) {
        return switch (type) {
            case T_INT -> new PrimitiveType("int");
            case T_FLOAT -> new PrimitiveType("float");
            case T_CHAR -> new PrimitiveType("char");
            case T_BOOL -> new PrimitiveType("bool");
            case T_VOID -> new PrimitiveType("void");
            case T_FUNCID -> new PrimitiveType("funcid");
            default -> null;
        };
    }

    private Type findComplexType(TokenType type) throws LexicalError, SourceReaderError, IOException {
        return switch (type) {
            case T_STRING -> parseStringType();
            case T_LIST -> parseListType();
            case T_TUPLE -> parseTupleType();
            case T_DICT -> parseDictType();
            default -> null;
        };
    }

    private StringType parseStringType() throws LexicalError, SourceReaderError, IOException {
        consumeToken();
        return new StringType();
    }

    private ListType parseListType() throws LexicalError, SourceReaderError, IOException {
        Optional<Type> parsedListTypeOpt;

        consumeToken();
        if (TypeUtils.isCorrectCollectionBeginning(lastToken, errorHandler, filename)) {return null;}

        consumeToken();
        parsedListTypeOpt = tryParseType();
        if (parsedListTypeOpt.isEmpty()) {return null;}

        consumeToken();
        if (TypeUtils.isCorrectCollectionEnding(lastToken, errorHandler, filename)) {return null;}

        consumeToken();
        return new ListType(parsedListTypeOpt.get());
    }

    private TupleType parseTupleType() throws LexicalError, SourceReaderError, IOException {
        Optional<Type> parsedTupleTypeOpt;
        List<Type> parsedTupleTypes = new ArrayList<>();

        consumeToken();
        if (TypeUtils.isCorrectCollectionBeginning(lastToken, errorHandler, filename)) {return null;}

        consumeToken();
        while (lastToken.type() != TokenType.T_GREATER) {
            parsedTupleTypeOpt = tryParseType();
            if (parsedTupleTypeOpt.isEmpty()) {return null;}
            parsedTupleTypes.add(parsedTupleTypeOpt.get());
            consumeToken();

            if (!TypeUtils.isCorrectCollectionCommaOrGreater(lastToken, errorHandler, filename)) {return null;}
            consumeToken();
        }

        return new TupleType(parsedTupleTypes);
    }

    private DictType parseDictType() throws LexicalError, SourceReaderError, IOException {
        Optional<Type> parsedKeyTypeOpt;
        Optional<Type> parsedValueTypeOpt;

        consumeToken();
        if (TypeUtils.isCorrectCollectionBeginning(lastToken, errorHandler, filename)) {return null;}

        consumeToken();
        parsedKeyTypeOpt = tryParseType();
        if (parsedKeyTypeOpt.isEmpty()) {return null;}

        consumeToken();
        if (!TypeUtils.isCorrectCollectionComma(lastToken, errorHandler, filename)) {return null;}

        consumeToken();
        parsedValueTypeOpt = tryParseType();
        if (parsedValueTypeOpt.isEmpty()) {return null;}

        consumeToken();
        if (TypeUtils.isCorrectCollectionEnding(lastToken, errorHandler, filename)) {return null;}

        consumeToken();
        return new DictType(parsedKeyTypeOpt.get(), parsedValueTypeOpt.get());
    }
}
