package parser.nodes.statements_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.ExpressionNode;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class ReturnStatementNode extends StatementNode {
    private final ExpressionNode expression;

    public ReturnStatementNode(Position position, ExpressionNode expression) {
        super(position);
        this.expression = expression;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Return(Expression(" + expression.toString() + "))";
    }
}
