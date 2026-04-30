package parser.nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper = true)
public abstract class MultipleChildNode extends Node {
    private final List<Node> children;

    public MultipleChildNode(Position position, List<Node> children) {
        super(position);
        this.children = children;
    }
}
