package parser.nodes.type_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class ComplexTypeNode extends TypeNode {
    private final List<TypeNode> types;

    public ComplexTypeNode(Position position, String name, List<TypeNode> types) {
        super(position, name);
        this.types = types;
    }

    @Override
    public String toString() {
        return "";
    }
}
