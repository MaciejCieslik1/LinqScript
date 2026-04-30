package parser.nodes.literal_nodes;

import lombok.Getter;
import source_reader.Position;

@Getter
public class BoolLitNode extends LitNode<Boolean> {

    public BoolLitNode(Position position, boolean value) {
        super(position, value);
    }

    @Override
    public String toString() {
        return "";
    }
}

