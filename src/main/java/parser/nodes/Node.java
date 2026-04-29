package parser.nodes;

import lombok.Getter;
import source_reader.Position;

@Getter
public abstract class Node {
    private final Position position;

    public Node(Position position) {
        this.position = position;
    }

    public abstract String toString();
}
