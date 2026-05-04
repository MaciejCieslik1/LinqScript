package parser.nodes.expression_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class IndexCallNode extends ExpressionNode {
    private final ExpressionNode object;
    private final ExpressionNode index;

    public IndexCallNode(Position position, ExpressionNode object, ExpressionNode index) {
        super(position);
        this.object = object;
        this.index = index;
    }

    @Override
    public String toString() {
        return "";
    }
}
