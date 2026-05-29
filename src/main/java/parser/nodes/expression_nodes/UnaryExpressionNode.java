package parser.nodes.expression_nodes;

import interpeter.visitor.Visitor;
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
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Unary(-, " + operand.toString() + ")";
    }
}
