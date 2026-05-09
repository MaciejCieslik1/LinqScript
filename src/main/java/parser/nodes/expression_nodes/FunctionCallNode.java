package parser.nodes.expression_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class FunctionCallNode extends ExpressionNode {
    private final ExpressionNode target;
    private final List<ExpressionNode> arguments;

    public FunctionCallNode(Position position, ExpressionNode target, List<ExpressionNode> arguments) {
        super(position);
        this.target = target;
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
