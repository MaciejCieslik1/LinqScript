package parser.nodes.expression_nodes;

import interpeter.interfaces.Visitor;
import lexer.TokenType;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper = true)
public class AggregateFunctionNode extends ExpressionNode {
    private final TokenType functionType;
    private final IdentifierNode argument;

    public AggregateFunctionNode(Position position, TokenType functionType, IdentifierNode argument) {
        super(position);
        this.functionType = functionType;
        this.argument = argument;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "AggregateFunction(" + functionType.toString() + ", " + argument.toString() + ")";
    }
}
