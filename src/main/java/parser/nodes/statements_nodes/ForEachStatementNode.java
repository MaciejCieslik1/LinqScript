package parser.nodes.statements_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.BlockNode;
import parser.nodes.expression_nodes.ExpressionNode;
import parser.nodes.type_nodes.TypeNode;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class ForEachStatementNode extends StatementNode {
    private final TypeNode type;
    private final String iteratorName;
    private final ExpressionNode collection;
    private final BlockNode body;

    public ForEachStatementNode(Position position, TypeNode type, String iteratorName, ExpressionNode collection,
            BlockNode body) {
        super(position);
        this.type = type;
        this.iteratorName = iteratorName;
        this.collection = collection;
        this.body = body;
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
