package parser.nodes.expression_nodes;

import interpeter.visitor.Visitor;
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
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Identifier(Name(" + name + "))";
    }
}
