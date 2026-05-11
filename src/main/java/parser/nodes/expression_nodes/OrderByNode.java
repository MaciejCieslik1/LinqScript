package parser.nodes.expression_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class OrderByNode extends ExpressionNode{
    private final IdentifierNode orderColumn;
    private final boolean isAscending;

    public OrderByNode(Position position, IdentifierNode orderColumn, boolean isAscending) {
        super(position);
        this.orderColumn = orderColumn;
        this.isAscending = isAscending;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "OrderBy(Identifier(" + orderColumn.toString() + "), isAscending(" + isAscending + "))";
    }
}
