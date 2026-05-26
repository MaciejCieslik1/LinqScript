package parser.nodes.literal_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class IntLitNode extends LitNode<Integer> {

    public IntLitNode(Position position, int value) {
        super(position, value);
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "int(" + getValue() + ")";
    }
}

