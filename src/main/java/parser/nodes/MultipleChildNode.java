package parser.nodes;

import lombok.Getter;
import source_reader.Position;

import java.util.List;

@Getter
public abstract class MultipleChildNode extends Node {
    private final List<Node> children;

    public MultipleChildNode(Position position, List<Node> children) {
        super(position);
        this.children = children;
    }
}
