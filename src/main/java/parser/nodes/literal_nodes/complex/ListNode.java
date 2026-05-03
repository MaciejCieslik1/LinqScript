package parser.nodes.literal_nodes.complex;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.ExpressionNode;
import parser.nodes.type_nodes.TypeNode;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class ListNode extends ExpressionNode {
    private final TypeNode type;
    private final List<ExpressionNode> elements;

    public ListNode(Position position, TypeNode type, List<ExpressionNode> elements) {
        super(position);
        this.type = type;
        this.elements = elements;
    }

    @Override
    public String toString() {
        return "";
    }
}
