package parser.nodes.operator_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.DoubleChildNode;
import parser.nodes.Node;
import parser.nodes.operator_nodes.operator_enums.AdditiveOperator;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class AdditiveOperatorNode extends DoubleChildNode {
    private final AdditiveOperator operator;

    public AdditiveOperatorNode(Position position, Node leftOperand, Node rightOperand, AdditiveOperator operator) {
        super(position, leftOperand, rightOperand);
        this.operator = operator;
    }

    @Override
    public String toString() {
        return "";
    }
}
