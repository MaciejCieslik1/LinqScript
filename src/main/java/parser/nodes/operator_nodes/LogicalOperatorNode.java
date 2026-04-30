package parser.nodes.operator_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.DoubleChildNode;
import parser.nodes.Node;
import parser.nodes.operator_nodes.operator_enums.LogicalOperator;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class LogicalOperatorNode extends DoubleChildNode {
    private final LogicalOperator operator;

    public LogicalOperatorNode(Position position, Node leftOperand, Node rightOperand, LogicalOperator operator) {
        super(position, leftOperand, rightOperand);
        this.operator = operator;
    }

    @Override
    public String toString() {
        return "";
    }
}
