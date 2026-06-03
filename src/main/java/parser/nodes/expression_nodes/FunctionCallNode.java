package parser.nodes.expression_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class FunctionCallNode extends ExpressionNode {
    private final ExpressionNode target;
    private final List<ExpressionNode> arguments;

    public FunctionCallNode(Position position, ExpressionNode target, List<ExpressionNode> arguments) {
        super(position);
        this.target = target;
        this.arguments = arguments;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder listRepresentation = new StringBuilder();
        for (ExpressionNode expression : arguments) {
            listRepresentation.append(expression.toString()).append(", ");
        }
        if (listRepresentation.length() < 2) {
            listRepresentation.append("()");
        }
        return "FunctionCall(LeftSide(" + target.toString() + "), Arguments([" +
            listRepresentation.substring(0, listRepresentation.length() - 2) + "]))";
    }
}
