package parser.nodes.statements_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.BlockNode;
import parser.nodes.expression_nodes.ExpressionNode;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class WhileStatementNode extends StatementNode {
    private final ExpressionNode condition;
    private final BlockNode body;

    public WhileStatementNode(Position position, ExpressionNode condition, BlockNode body) {
        super(position);
        this.condition = condition;
        this.body = body;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "While(Condition(" + condition.toString() + "), Body(" + body.toString() + "))";
    }
}
