package parser.nodes.statements_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.ExpressionNode;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class WhileStatementNode extends StatementNode {
    private final ExpressionNode condition;
    private final StatementNode body;

    public WhileStatementNode(Position position, ExpressionNode condition, StatementNode body) {
        super(position);
        this.condition = condition;
        this.body = body;
    }

    @Override
    public String toString() {
        return "";
    }
}
