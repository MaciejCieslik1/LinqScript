package parser.nodes.literal_nodes.complex;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.ExpressionNode;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper = true)
public class DictNode extends ExpressionNode {
    private final List<ExpressionNode> keys;
    private final List<ExpressionNode> values;

    public DictNode(Position position, List<ExpressionNode> keys, List<ExpressionNode> values) {
        super(position);
        this.keys = keys;
        this.values = values;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "";
    }
}
