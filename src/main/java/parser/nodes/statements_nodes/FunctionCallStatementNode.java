package parser.nodes.statements_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.FunctionCallNode;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class FunctionCallStatementNode extends StatementNode {

    private final FunctionCallNode call;

    public FunctionCallStatementNode(Position position, FunctionCallNode call) {
        super(position);
        this.call = call;
    }

    public FunctionCallNode getCall() {
        return call;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "FunctionStatementCall(" + call.toString() + ")";
    }
}
