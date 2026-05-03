package parser.nodes.expression_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public abstract class ExpressionNode extends Node {
    public ExpressionNode(Position position) {
        super(position);
    }
}
