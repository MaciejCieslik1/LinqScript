package parser.nodes.literal_nodes;

import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

@Getter
public class StringLitNode extends Node {
    private final String value;

    public StringLitNode(Position position, String value) {
        super(position);
        this.value = value;
    }

    @Override
    public String toString() {
        return "";
    }
}

