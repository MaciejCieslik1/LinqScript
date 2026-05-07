package parser.nodes.expression_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class MethodCallNode extends ExpressionNode {
    private final ExpressionNode object;
    private final String methodName;
    private final List<ExpressionNode> arguments;

    public MethodCallNode(Position position, ExpressionNode object, String methodName,
            List<ExpressionNode> arguments) {
        super(position);
        this.object = object;
        this.methodName = methodName;
        this.arguments = arguments;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "";
    }
}
