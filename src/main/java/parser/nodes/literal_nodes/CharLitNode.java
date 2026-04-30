package parser.nodes.literal_nodes;

import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

@Getter
public class CharLitNode extends Node {
    private final char value;

    public CharLitNode(Position position, char value) {
        super(position);
        this.value = value;
    }

    @Override
    public String toString() {
        return "";
    }
}

