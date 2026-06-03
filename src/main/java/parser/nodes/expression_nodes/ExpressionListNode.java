package parser.nodes.expression_nodes;

import interpeter.interfaces.Visitor;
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
        if (listRepresentation.length() < 2) {
            listRepresentation.append("[]");
        }
        return "ExpressionList([" + listRepresentation.substring(0, listRepresentation.length() - 2) + "])";
    }
}
