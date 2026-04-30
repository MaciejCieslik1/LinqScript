package parser.nodes.literal_nodes;

import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

@Getter
public class FloatLitNode extends Node {
    private final float value;

    public FloatLitNode(Position position, float value) {
        super(position);
        this.value = value;
    }

    @Override
    public String toString() {
        return "";
    }
}

