package parser.nodes.literal_nodes.complex;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.ExpressionNode;
import parser.nodes.type_nodes.TypeNode;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class TupleNode extends ExpressionNode {
    private final List<TypeNode> types;
    private final List<ExpressionNode> elements;

    public TupleNode(Position position, List<TypeNode> types, List<ExpressionNode> elements) {
        super(position);
        this.types = types;
        this.elements = elements;
    }

    @Override
    public String toString() {
        return "";
    }
}
