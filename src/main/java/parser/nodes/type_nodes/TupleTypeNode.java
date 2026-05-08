package parser.nodes.type_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

import java.util.List;
import java.util.stream.Collectors;

@Getter
@EqualsAndHashCode(callSuper = true)
public class TupleTypeNode extends TypeNode {
    private final List<TypeNode> elementTypes;

    public TupleTypeNode(Position position, List<TypeNode> elementTypes) {
        super(position);
        this.elementTypes = elementTypes;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "<" + elementTypes.stream()
                .map(Object::toString)
                .collect(Collectors.joining(", ")) + ">";
    }
}