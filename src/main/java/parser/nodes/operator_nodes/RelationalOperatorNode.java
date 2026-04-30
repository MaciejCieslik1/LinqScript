package parser.nodes.operator_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.DoubleChildNode;
import parser.nodes.Node;
import parser.nodes.operator_nodes.operator_enums.RelationalOperator;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class RelationalOperatorNode extends DoubleChildNode {
    private final RelationalOperator operator;

    public RelationalOperatorNode(Position position, Node leftOperand, Node rightOperand,
          RelationalOperator operator) {
        super(position, leftOperand, rightOperand);
        this.operator = operator;
    }

    @Override
    public String toString() {
        return "";
    }
}
