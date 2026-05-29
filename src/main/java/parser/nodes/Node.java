package parser.nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode
public abstract class Node {
    private final Position position;

    public Node(Position position) {
        this.position = position;
    }

    public abstract <T> T accept(Visitor<T> visitor);

    public abstract String toString();
}
