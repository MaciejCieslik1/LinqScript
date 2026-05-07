package parser.nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.type_nodes.TypeNode;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class ParameterNode extends Node {
    private final TypeNode type;
    private final String name;

    public ParameterNode(Position position, TypeNode type, String name) {
        super(position);
        this.type = type;
        this.name = name;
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
