package parser.nodes.literal_nodes;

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
    public String toString() {
        return "";
    }
}

