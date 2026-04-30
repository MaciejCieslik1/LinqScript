package parser.nodes.literal_nodes;

import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

@Getter
public class BoolLitNode extends Node {
    private final boolean value;

    public BoolLitNode(Position position, boolean value) {
        super(position);
        this.value = value;
    }

    @Override
    public String toString() {
        return "";
    }
}

