package parser.nodes.type_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class DictTypeNode extends TypeNode {
    private final TypeNode keyType;
    private final TypeNode valueType;

    public DictTypeNode(Position position, TypeNode keyType, TypeNode valueType) {
        super(position);
        this.keyType = keyType;
        this.valueType = valueType;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Type(Dict<" + keyType.toString() + ", " + valueType.toString() + ">)";
    }
}