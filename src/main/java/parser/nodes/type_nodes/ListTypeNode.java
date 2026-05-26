package parser.nodes.type_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class ListTypeNode extends TypeNode {
    private final TypeNode elementType;

    public ListTypeNode(Position position, TypeNode elementType) {
        super(position);
        this.elementType = elementType;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Type(List<" + elementType.toString() + ">)";
    }
}