package parser.nodes.statements_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.ExpressionNode;
import parser.nodes.Node;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class AssignmentNode extends StatementNode {
    private final Node leftNode;
    private final Node rightNode;

    public AssignmentNode(Position position, ExpressionNode leftNode, ExpressionNode rightNode) {
        super(position);
        this.leftNode = leftNode;
        this.rightNode = rightNode;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Assignment(ExpressionLeft(" + leftNode.toString() + "), ExpressionRight(" + rightNode.toString() + "))";
    }
}
