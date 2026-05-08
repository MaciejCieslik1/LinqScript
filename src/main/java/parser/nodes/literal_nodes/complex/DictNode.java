package parser.nodes.literal_nodes.complex;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.ExpressionNode;
import parser.nodes.type_nodes.TypeNode;
import source_reader.Position;

import java.util.Map;

@Getter
@EqualsAndHashCode(callSuper = true)
public class DictNode extends ExpressionNode {
    private final Map<TypeNode, TypeNode> pairs;

    public DictNode(Position position, Map<TypeNode, TypeNode> pairs) {
        super(position);
        this.pairs = pairs;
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
