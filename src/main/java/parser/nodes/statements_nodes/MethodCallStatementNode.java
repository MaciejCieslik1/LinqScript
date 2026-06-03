package parser.nodes.statements_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.MethodCallNode;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class MethodCallStatementNode extends StatementNode {

    private final MethodCallNode call;

    public MethodCallStatementNode(Position position, MethodCallNode call) {
        super(position);
        this.call = call;
    }

    public MethodCallNode getCall() {
        return call;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "MethodStatementCall(" + call.toString() + ")";
    }
}
