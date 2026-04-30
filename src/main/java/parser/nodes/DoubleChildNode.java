package parser.nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public abstract class DoubleChildNode extends Node {
    private final Node leftChild;
    private final Node rightChild;

    public DoubleChildNode(Position position, Node leftChild, Node rightChild) {
        super(position);
        this.leftChild = leftChild;
        this.rightChild = rightChild;
    }
}
