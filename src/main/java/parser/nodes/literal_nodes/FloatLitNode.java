package parser.nodes.literal_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class FloatLitNode extends LitNode<Float> {

    public FloatLitNode(Position position, float value) {
        super(position, value);
    }

    @Override
    public String toString() {
        return "";
    }
}

