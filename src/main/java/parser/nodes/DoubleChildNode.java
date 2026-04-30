package parser.nodes;

import lombok.Getter;
import source_reader.Position;

@Getter
public abstract class DoubleChildNode extends Node {
    private final Node leftChild;
    private final Node rightChild;

    public DoubleChildNode(Position position, Node leftChild, Node rightChild) {
        super(position);
        this.leftChild = leftChild;
        this.rightChild = rightChild;
    }
}
