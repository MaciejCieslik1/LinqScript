package parser.nodes.statements_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public abstract class StatementNode extends Node {
    public StatementNode(Position position) {
        super(position);
    }
}
