package parser.nodes;

import lombok.Getter;
import source_reader.Position;

import java.util.List;

@Getter
public class ProgramNode extends Node {
    private final List<Node> statements;

    public ProgramNode(List<Node> statements) {
        super(new Position(1, 1));
        this.statements = statements;
    }

    @Override
    public String toString() {
        return "";
    }
}
