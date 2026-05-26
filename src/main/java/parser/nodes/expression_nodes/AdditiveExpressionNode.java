package parser.nodes.expression_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.Node;
import parser.nodes.expression_nodes.operators.AdditiveOperator;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class AdditiveExpressionNode extends ExpressionNode {
    private final AdditiveOperator operator;
    private final Node leftOperand;
    private final Node rightOperand;

    public AdditiveExpressionNode(Position position, Node leftOperand, Node rightOperand,
          AdditiveOperator operator) {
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
        return "Additive(" + operator.toString() + ", " + leftOperand.toString() + ", " +
            rightOperand.toString() + ")";
    }
}
