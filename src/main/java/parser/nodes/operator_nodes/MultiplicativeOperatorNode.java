package parser.nodes.operator_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.DoubleChildNode;
import parser.nodes.Node;
import parser.nodes.operator_nodes.operator_enums.MultiplicativeOperator;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class MultiplicativeOperatorNode extends DoubleChildNode {
    private final MultiplicativeOperator operator;

    public MultiplicativeOperatorNode(Position position, Node leftOperand, Node rightOperand,
          MultiplicativeOperator operator) {
        super(position, leftOperand, rightOperand);
        this.operator = operator;
    }

    @Override
    public String toString() {
        return "";
    }
}
