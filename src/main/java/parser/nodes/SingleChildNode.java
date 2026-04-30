package parser.nodes;

import lombok.Getter;
import source_reader.Position;

@Getter
public abstract class SingleChildNode extends Node {
    private final Node child;

    public SingleChildNode(Position position, Node child) {
        super(position);
        this.child = child;
    }
}
