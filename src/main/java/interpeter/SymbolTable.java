package interpeter;

import interpeter.exceptions.symbol_table_exceptions.InvalidConversionError;
import interpeter.exceptions.symbol_table_exceptions.*;
import interpeter.values.*;
import parser.nodes.FunctionDefinitionNode;

import java.util.*;

public class SymbolTable {

    private final Deque<Map<String, RuntimeValue>> scopes = new ArrayDeque<>();
    private final Map<String, FunctionDefinitionNode> functions = new HashMap<>();

    public SymbolTable() {
        registerBuiltInFunctions();
    }

    private void registerBuiltInFunctions() {
        functions.put("print", createPrint());
        functions.put("input", createInput());
        functions.put("toInt", createToInt());
        functions.put("toFloat", createToFloat());
        functions.put("toChar", createToChar());
        functions.put("toBool", createToBool());
        functions.put("toString", createToString());
        functions.put("toFuncid", createToFuncid());
    }

    private BuiltInFunctionNode createPrint() {
        return new BuiltInFunctionNode("print", args -> {
            System.out.println(args.get(0).toString());
            return null;
        });
    }

    private BuiltInFunctionNode createInput() {
        return new BuiltInFunctionNode("input", args -> {
            Scanner scanner = new Scanner(System.in);
            return new LsString(scanner.nextLine());
        });
    }

    private BuiltInFunctionNode createToInt() {
        return new BuiltInFunctionNode("toInt", args -> {
            RuntimeValue arg = args.get(0);
            if (arg.isInt()) return new LsInt(arg.asInt());
            if (arg.isFloat()) return new LsInt((int) arg.asFloat());
            if (arg.isChar()) return new LsInt(arg.asChar() - '0');
            if (arg.isString()) {
                try {
                    return new LsInt(Integer.parseInt(arg.asString().toString()));
                } catch (NumberFormatException e) {
                    throw new InvalidConversionError("Cannot convert characters to int");
                }
            }
            throw new InvalidConversionError("Cannot convert " + arg.getTypeName() + " to int");
        });
    }

    private BuiltInFunctionNode createToFloat() {
        return new BuiltInFunctionNode("toFloat", args -> {
            RuntimeValue arg = args.get(0);
            if (arg.isFloat()) return new LsFloat(arg.asFloat());
            if (arg.isInt()) return new LsFloat((float) arg.asInt());
            if (arg.isChar()) return new LsFloat((float) arg.asChar());
            if (arg.isString()) {
                try {
                    return new LsFloat(Float.parseFloat(arg.asString().toString()));
                } catch (NumberFormatException e) {
                    throw new InvalidConversionError("Cannot convert string to float");
                }
            }
            throw new InvalidConversionError("Cannot convert " + arg.getTypeName() + " to float");
        });
    }

    private BuiltInFunctionNode createToChar() {
        return new BuiltInFunctionNode("toChar", args -> {
            RuntimeValue arg = args.get(0);
            if (arg.isChar()) return new LsChar(arg.asChar());
            if (arg.isInt()) return new LsChar((char) (arg.asInt() + '0'));
            if (arg.isString()) {
                String str = arg.asString().toString();
                if (str.length() != 1)
                    throw new InvalidConversionError("Cannot convert string to char");
                return new LsChar(str.charAt(0));
            }
            throw new InvalidConversionError("Cannot convert " + arg.getTypeName() + " to char");
        });
    }

    private BuiltInFunctionNode createToBool() {
        return new BuiltInFunctionNode("toBool", args -> {
            RuntimeValue arg = args.get(0);
            if (arg.isString()) {
                String str = arg.asString().toString();
                if (str.equals("true")) return new LsBool(true);
                if (str.equals("false")) return new LsBool(false);
                throw new InvalidConversionError("Cannot convert string to bool");
            }
            throw new InvalidConversionError("Cannot convert " + arg.getTypeName() + " to bool");
        });
    }

    private BuiltInFunctionNode createToString() {
        return new BuiltInFunctionNode("toString", args ->
                new LsString(args.get(0).toString())
        );
    }

    private BuiltInFunctionNode createToFuncid() {
        return new BuiltInFunctionNode("toFuncid", args -> {
            RuntimeValue arg = args.get(0);
            if (!arg.isString())
                throw new InvalidConversionError("Cannot convert " + arg.getTypeName() + " to funcid");
            String name = arg.asString().toString();
            if (!functions.containsKey(name))
                throw new InvalidConversionError("No function with name: " + name);
            return new LsFuncid(name);
        });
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
                RuntimeValue existingValue = scope.get(name);

                if (!existingValue.getTypeName().equals(value.getTypeName())) {
                    throw new InvalidConversionError("Cannot assign value of type " + value.getTypeName() +
                            " to variable '" + name + "' of type " + existingValue.getTypeName());
                }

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