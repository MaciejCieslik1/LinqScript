package parser.nodes.literal_nodes;

import lombok.Getter;
import source_reader.Position;

@Getter
public class StringLitNode extends LitNode<String> {

    public StringLitNode(Position position, String value) {
        super(position, value);
    }

    @Override
    public String toString() {
        return "";
    }
}
