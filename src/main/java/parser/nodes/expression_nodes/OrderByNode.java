package parser.nodes.expression_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class OrderByNode extends ExpressionNode{
    private final ExpressionNode orderColumn;
    private final boolean isAscending;

    public OrderByNode(Position position, ExpressionNode orderColumn, boolean isAscending) {
        super(position);
        this.orderColumn = orderColumn;
        this.isAscending = isAscending;
    }

    @Override
    public String toString() {
        return "";
    }
}
