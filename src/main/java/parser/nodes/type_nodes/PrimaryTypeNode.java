package parser.nodes.type_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class PrimaryTypeNode extends TypeNode {
    private final String name;

    public PrimaryTypeNode(Position position, String name) {
        super(position);
        this.name = name;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Type(" + name + ")";
    }
}
