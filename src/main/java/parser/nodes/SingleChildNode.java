package parser.nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public abstract class SingleChildNode extends Node {
    private final Node child;

    public SingleChildNode(Position position, Node child) {
        super(position);
        this.child = child;
    }
}
