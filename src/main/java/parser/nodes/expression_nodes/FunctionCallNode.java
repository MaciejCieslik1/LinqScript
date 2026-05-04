package parser.nodes.expression_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class FunctionCallNode extends ExpressionNode {
    private final String name;
    private final List<Node> arguments;

    public FunctionCallNode(Position position, String name, List<Node> arguments) {
        super(position);
        this.name = name;
        this.arguments = arguments;
    }

    @Override
    public String toString() {
        return "";
    }
}
