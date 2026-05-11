package parser.nodes.expression_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;
import java.util.List;

@Getter
@EqualsAndHashCode(callSuper = true)
public class ExpressionListNode extends ExpressionNode {
    private final List<ExpressionNode> expressions;

    public ExpressionListNode(Position position, List<ExpressionNode> expressions) {
        super(position);
        this.expressions = expressions;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder listRepresentation = new StringBuilder();
        for (ExpressionNode expression : expressions) {
            listRepresentation.append(expression.toString()).append(", ");
        }
        return "ExpressionList([" + listRepresentation.substring(0, expressions.size() - 2) + "])";
    }
}
