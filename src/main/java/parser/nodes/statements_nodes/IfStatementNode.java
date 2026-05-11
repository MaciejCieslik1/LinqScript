package parser.nodes.statements_nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.BlockNode;
import parser.nodes.expression_nodes.ExpressionNode;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class IfStatementNode extends StatementNode {
    private final ExpressionNode ifCondition;
    private final BlockNode ifBody;
    private final List<ExpressionNode> elifConditions;
    private final List<BlockNode> elifBlocks;
    private final BlockNode elseBlock;

    public IfStatementNode(Position position, ExpressionNode ifCondition, BlockNode ifBody,
           List<ExpressionNode> elifConditions, List<BlockNode> elifBlocks, BlockNode elseBlock) {
        super(position);
        this.ifCondition = ifCondition;
        this.ifBody = ifBody;
        this.elifConditions = elifConditions;
        this.elifBlocks = elifBlocks;
        this.elseBlock = elseBlock;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder elifsRepresentation = new StringBuilder();
        for (int i  = 0; i < elifBlocks.size(); i++) {
            elifsRepresentation.append("Condition(").append(elifConditions.get(i).toString())
                .append("), Block( ").append(elifBlocks.get(i).toString()).append("), ");
        }
        return "If(Condition(" + ifCondition.toString() + "), Elifs([" + elifsRepresentation + "]), Block(" +
                elseBlock.toString() + "))";
    }
}
