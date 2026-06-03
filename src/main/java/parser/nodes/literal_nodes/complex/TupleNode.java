package parser.nodes.literal_nodes.complex;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.ExpressionNode;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class TupleNode extends ExpressionNode {
    private final List<ExpressionNode> elements;

    public TupleNode(Position position, List<ExpressionNode> elements) {
        super(position);
        this.elements = elements;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder listRepresentation = new StringBuilder();
        for (ExpressionNode expression : elements) {
            listRepresentation.append(expression.toString()).append(", ");
        }
        return "Tuple<" + listRepresentation.substring(0, listRepresentation.length() - 2) + ">";
    }
}
