package parser.nodes.expression_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class IndexCallNode extends ExpressionNode {
    private final ExpressionNode object;
    private final ExpressionNode index;

    public IndexCallNode(Position position, ExpressionNode object, ExpressionNode index) {
        super(position);
        this.object = object;
        this.index = index;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "IndexCall(Object(" + object.toString() + "), Index(" + index.toString() + "))";
    }
}
