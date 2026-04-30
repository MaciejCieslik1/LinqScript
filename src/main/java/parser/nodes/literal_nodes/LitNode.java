package parser.nodes.literal_nodes;

import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

@Getter
public abstract class LitNode<T> extends Node {
    private final T value;

    public LitNode(Position position, T value) {
        super(position);
        this.value = value;
    }
}
