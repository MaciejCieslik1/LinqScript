package parser.nodes.expression_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.literal_nodes.IntLitNode;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class LinqQueryNode extends ExpressionNode {
    private final IdentifierNode keyName;
    private final IdentifierNode valueName;
    private final ExpressionNode source;
    private final ExpressionNode condition;
    private final ExpressionNode orderBy;
    private final boolean isAsc;
    private final IntLitNode takeAmount;
    private final ExpressionNode selectResult;

    public LinqQueryNode(Position position, IdentifierNode keyName, IdentifierNode valueName,
         ExpressionNode source, ExpressionNode condition, ExpressionNode orderBy, boolean isAsc,
         IntLitNode takeAmount, ExpressionNode selectResult) {
        super(position);
        this.keyName = keyName;
        this.valueName = valueName;
        this.source = source;
        this.condition = condition;
        this.orderBy = orderBy;
        this.isAsc = isAsc;
        this.takeAmount = takeAmount;
        this.selectResult = selectResult;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "LinQuery(FirstIdentifier(" + keyName.toString() + "), SecondIdentifier(" + valueName.toString() +
            "), " + "Source(" + source.toString() + "), Condition(" + condition.toString() + "), OrderBy(" +
            orderBy.toString() + "), IsAscending(" + isAsc + "), TakeAmount(" + takeAmount.toString() +
            "), SelectResult(" + selectResult.toString() + "))";
    }
}
