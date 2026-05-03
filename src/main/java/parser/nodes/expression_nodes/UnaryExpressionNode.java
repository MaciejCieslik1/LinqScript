package parser.nodes.expression_nodes;

import lombok.EqualsAndHashCode;
import parser.nodes.Node;
import source_reader.Position;

@EqualsAndHashCode(callSuper = true)
public class UnaryExpressionNode extends ExpressionNode {
    private final Node operand;

    public UnaryExpressionNode(Position position, Node operand) {
        super(position);
        this.operand = operand;
    }

    @Override
    public String toString() {
        return "";
    }
}
