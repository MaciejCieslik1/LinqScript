package parser.nodes.expression_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.AggregateFunctionNode;
import parser.nodes.literal_nodes.IntLitNode;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class LinqQueryNode extends ExpressionNode {
    private final String keyName;
    private final String valueName;
    private final ExpressionNode source;
    private final ExpressionNode condition;
    private final OrderByNode ordering;
    private final IntLitNode takeAmount;
    private final List<ExpressionNode> expressions;
    private final AggregateFunctionNode aggregateFunction;

    public LinqQueryNode(Position position, String keyName, String valueName, ExpressionNode source,
         ExpressionNode condition, OrderByNode ordering, IntLitNode takeAmount, List<ExpressionNode> expressions,
         AggregateFunctionNode aggregateFunction) {
        super(position);
        this.keyName = keyName;
        this.valueName = valueName;
        this.source = source;
        this.condition = condition;
        this.ordering = ordering;
        this.takeAmount = takeAmount;
        this.expressions = expressions;
        this.aggregateFunction = aggregateFunction;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "";
    }
}
