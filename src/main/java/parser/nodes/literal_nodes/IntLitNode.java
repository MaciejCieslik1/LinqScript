package parser.nodes.literal_nodes;

import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

@Getter
public class IntLitNode extends Node {
    private final int value;

    public IntLitNode(Position position, int value) {
        super(position);
        this.value = value;
    }

    @Override
    public String toString() {
        return "";
    }
}

