package parser.nodes.type_nodes;

import lombok.EqualsAndHashCode;
import source_reader.Position;

@EqualsAndHashCode(callSuper=true)
public class PrimaryTypeNode extends TypeNode {
    public PrimaryTypeNode(Position position, String name) {
        super(position, name);
    }

    @Override
    public String toString() {
        return "";
    }
}
