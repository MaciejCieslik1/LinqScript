package parser.nodes.expression_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class IdentifierNode extends ExpressionNode {
    private final String name;

    public IdentifierNode(Position position, String identifier) {
        super(position);
        this.name = identifier;
    }

    @Override
    public String toString() {
        return "";
    }
}
