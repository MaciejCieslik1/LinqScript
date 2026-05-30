package interpeter;

import interpeter.interfaces.Visitor;
import interpeter.values.RuntimeValue;
import parser.nodes.FunctionDefinitionNode;
import parser.nodes.expression_nodes.IdentifierNode;
import source_reader.Position;

import java.util.List;
import java.util.function.Function;

public class BuiltInFunctionNode extends FunctionDefinitionNode {
    private final Function<List<RuntimeValue>, RuntimeValue> implementation;

    public BuiltInFunctionNode(String name, Function<List<RuntimeValue>, RuntimeValue> implementation) {
        super(new Position(0, 0), null, new IdentifierNode(new Position(0, 0),
            name), List.of(), null);
        this.implementation = implementation;
    }

    public RuntimeValue execute(List<RuntimeValue> arguments) {
        return implementation.apply(arguments);
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        throw new IllegalStateException("BuiltInFunctionNode should not be called");
    }
}