package parser.nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.statements_nodes.StatementNode;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper = true)
public class BlockNode extends Node {
    private final List<StatementNode> statements;

    public BlockNode(Position position, List<StatementNode> statements) {
        super(position);
        this.statements = statements;
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        StringBuilder listRepresentation = new StringBuilder();
        for (StatementNode expression : statements) {
            listRepresentation.append("Statement(").append(expression.toString()).append("), ");
        }
        if (listRepresentation.length() < 2) { listRepresentation.append("[]"); }
        return "Block([" + listRepresentation.substring(0, listRepresentation.length() - 2) + "])";
    }
}
