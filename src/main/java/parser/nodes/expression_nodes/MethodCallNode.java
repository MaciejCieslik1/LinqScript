package parser.nodes.expression_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class MethodCallNode extends ExpressionNode {
    private final ExpressionNode object;
    private final IdentifierNode methodIdentifier;
    private final List<ExpressionNode> arguments;

    public MethodCallNode(Position position, ExpressionNode object, IdentifierNode methodIdentifier,
            List<ExpressionNode> arguments) {
        super(position);
        this.object = object;
        this.methodIdentifier = methodIdentifier;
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
        return "MethodCall(Object(" + object.toString() + "), " + methodIdentifier.toString() +
                ", ArgumentsList([" + listRepresentation.substring(0, listRepresentation.length() - 2) + "]))";
    }
}
