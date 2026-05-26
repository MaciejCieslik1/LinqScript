package parser.nodes.expression_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.Node;
import parser.nodes.expression_nodes.operators.MultiplicativeOperator;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class MultiplicativeExpressionNode extends ExpressionNode {
    private final MultiplicativeOperator operator;
    private final Node leftOperand;
    private final Node rightOperand;

    public MultiplicativeExpressionNode(Position position, Node leftOperand, Node rightOperand,
            MultiplicativeOperator operator) {
        super(position);
        this.operator = operator;
        this.leftOperand = leftOperand;
        this.rightOperand = rightOperand;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Multiplicative(" + operator.toString() + ", " + leftOperand.toString() + ", " +
                rightOperand.toString() + ")";
    }
}
