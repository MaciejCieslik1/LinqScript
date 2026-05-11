package parser.nodes.statements_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.ExpressionNode;
import parser.nodes.expression_nodes.IdentifierNode;
import parser.nodes.type_nodes.TypeNode;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class VariableDeclarationNode extends StatementNode {
    private final TypeNode type;
    private final IdentifierNode identifier;
    private final ExpressionNode initializer;

    public VariableDeclarationNode(Position position, TypeNode type, IdentifierNode identifier,
           ExpressionNode initializer) {
        super(position);
        this.type = type;
        this.identifier = identifier;
        this.initializer = initializer;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "Declaration(Type(" + type.toString() + "), Identifier(" + identifier.toString() +
                "), Expression(" + initializer.toString() + "))";
    }
}
