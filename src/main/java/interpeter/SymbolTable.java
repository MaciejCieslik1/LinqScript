package interpeter;

import interpeter.exceptions.symbol_table_exceptions.*;
import interpeter.values.RuntimeValue;
import parser.nodes.FunctionDefinitionNode;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

public class SymbolTable {

    private final Deque<Map<String, RuntimeValue>> scopes = new ArrayDeque<>();
    private final Map<String, FunctionDefinitionNode> functions = new HashMap<>();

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
