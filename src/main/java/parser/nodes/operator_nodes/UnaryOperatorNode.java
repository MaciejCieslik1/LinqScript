package parser.nodes.operator_nodes;

import lombok.EqualsAndHashCode;
import parser.nodes.Node;
import parser.nodes.SingleChildNode;
import source_reader.Position;

@EqualsAndHashCode(callSuper = true)
public class UnaryOperatorNode extends SingleChildNode {

    public UnaryOperatorNode(Position position, Node operand) {
        super(position, operand);
    }

    @Override
    public String toString() {
        return "";
    }
}
