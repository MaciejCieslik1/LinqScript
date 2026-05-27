package interpeter;

import interpeter.exceptions.InvalidConversionError;
import interpeter.exceptions.symbol_table_exceptions.*;
import interpeter.values.*;
import parser.nodes.BlockNode;
import parser.nodes.FunctionDefinitionNode;
import parser.nodes.ParameterNode;
import parser.nodes.expression_nodes.IdentifierNode;
import parser.nodes.type_nodes.TypeNode;
import source_reader.Position;

import java.util.*;

public class SymbolTable {

    private final Deque<Map<String, RuntimeValue>> scopes = new ArrayDeque<>();
    private final Map<String, FunctionDefinitionNode> functions = new HashMap<>();

    public SymbolTable() {
        registerBuiltInFunctions();
    }

    private void registerBuiltInFunctions() {
        registerBuiltInFunction("print", printBuiltIn);
        registerBuiltInFunction("print", inputBuiltIn);
        registerBuiltInFunction("print", toIntBuiltIn);
        registerBuiltInFunction("print", toFloatBuiltIn);
        registerBuiltInFunction("print", toCharBuiltIn);
        registerBuiltInFunction("print", toBoolBuiltIn);
        registerBuiltInFunction("print", toStringBuiltIn);
        registerBuiltInFunction("print", toFuncidBuiltIn);
    }

    private void printBuiltIn(RuntimeValue argument) {
        System.out.println(argument.toString());
    }

    private LsString inputBuiltIn() {
        Scanner scanner = new Scanner(System.in);
        return new LsString(scanner.nextLine());
    }

    private LsInt toIntBuiltIn(RuntimeValue argument, String filename, Position position) {
        if (argument.isInt()) {
            return new LsInt(argument.asInt());
        }
        if (argument.isFloat()) {
            return new LsInt((int) argument.asFloat());
        }
        else {
            try {
                return new LsInt(Integer.parseInt(argument.toString()));
            }
            catch (NumberFormatException e) {
                throw new InvalidConversionError(filename, position,
                    "Cannot convert characters: " + argument + " to int");
            }
        }
    }

    private LsFloat toFloatBuiltIn(RuntimeValue argument, String filename, Position position) {
        if (argument.isFloat()) {
            return new LsFloat(argument.asFloat());
        }
        if (argument.isInt()) {
            return new LsFloat((float) argument.asInt());
        }
        else {
            try {
                return new LsFloat(Float.parseFloat(argument.toString()));
            }
            catch (NumberFormatException e) {
                throw new InvalidConversionError(filename, position,
                        "Cannot convert characters: " + argument + " to float");
            }
        }
    }

    private LsChar toCharBuiltIn(RuntimeValue argument, String filename, Position position) {
        if (argument.isChar()) {
            return new LsChar(argument.asChar());
        }
        if (argument.isInt() && argument.asInt() >= 0 & argument.asInt() < 10) {
            return new LsChar((char) argument.asInt());
        }
        if (argument.isString()) {
            String stringArgument = argument.asString().toString();

            if (stringArgument.length() != 1)
                throw new InvalidConversionError(filename, position,
                    "Cannot convert characters: " + argument + " to char");
            return new LsChar(stringArgument.charAt(0));
        }
        throw new InvalidConversionError(filename, position,
            "Cannot convert " + argument.getTypeName() + " to char");
    }

    private LsBool toBoolBuiltIn(RuntimeValue argument, String filename, Position position) {
        if (argument.isString()) {
            String str = argument.asString().toString();
            if (str.equals("true")) {
                return new LsBool(true);
            }
            if (str.equals("false")) {
                return new LsBool(false);
            }
            throw new InvalidConversionError(filename, position,
                "Cannot convert characters: " + argument + " to bool");
        }
        throw new InvalidConversionError(filename, position,
            "Cannot convert " + argument.getTypeName() + " to bool");
    }

    private LsString toStringBuiltIn(RuntimeValue argument, String filename, Position position) {
        return new LsString(argument.toString());
    }

    private LsFuncid toFuncidBuiltIn(RuntimeValue argument, String filename, Position position) {
        if (!argument.isString())
            throw new InvalidConversionError(filename, position,
                    "Cannot convert characters: " + argument + " to funcid");

        String name = argument.asString().toString();
        if (!functions.containsKey(name))
            throw new InvalidConversionError(filename, position,
                    "No function name found in symbol table: " + name);

        return new LsFuncid(name);
    }

    private void registerBuiltInFunction(String name, TypeNode returnType, IdentifierNode identifier,
             List<ParameterNode> parameters, BlockNode body) {
        functions.put(name, new FunctionDefinitionNode(new Position(0, 0), returnType,
                identifier, parameters, body));
    }

    public void pushScope() {
        scopes.push(new HashMap<>());
    }

    public void popScope() {
        if (scopes.isEmpty()) {
            throw new EmptyScopeError("Scopes stack is empty");
        }
        scopes.pop();
    }

    public void declareVariable(String name, RuntimeValue value) {
        Map<String, RuntimeValue> current = scopes.peek();
        if (current == null) {
            throw new EmptyScopeError("Scopes stack is empty");
        }
        if (current.containsKey(name)) {
            throw new VariableRedefinitionError("Variable with this name: " + name +
                " already exists in this scope");
        }
        current.put(name, value);
    }

    public RuntimeValue getVariable(String name) {
        for (Map<String, RuntimeValue> scope : scopes) {
            if (scope.containsKey(name)) return scope.get(name);
        }
        throw new UndeclaredVariableError("Variable with this name is not declared: " + name);
    }

    public void reassignVariable(String name, RuntimeValue value) {
        for (Map<String, RuntimeValue> scope : scopes) {
            if (scope.containsKey(name)) {
                scope.put(name, value);
                return;
            }
        }
        throw new UndeclaredVariableError("Variable with this name is not declared: " + name);
    }

    public void declareFunction(String name, FunctionDefinitionNode node) {
        if (functions.containsKey(name)) {
            throw new FunctionAlreadyDeclaredError("Function with name: " + name + " is already declared");
        }
        functions.put(name, node);
    }

    public FunctionDefinitionNode getFunction(String name) {
        if (!functions.containsKey(name)) {
            throw new UndeclaredFunctionError("Function with name: " + name + " is not declared");
        }
        return functions.get(name);
    }
}
