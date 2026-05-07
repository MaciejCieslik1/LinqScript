package parser.nodes.statements_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.Node;
import parser.nodes.type_nodes.TypeNode;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class VariableDeclarationNode extends StatementNode {
    private final TypeNode type;
    private final String name;
    private final Node initializer;

    public VariableDeclarationNode(Position position, TypeNode type, String name, Node initializer) {
        super(position);
        this.type = type;
        this.name = name;
        this.initializer = initializer;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "";
    }
}
