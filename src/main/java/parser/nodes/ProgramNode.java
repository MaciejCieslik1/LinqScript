package parser.nodes;

import lombok.Getter;
import source_reader.Position;

import java.util.List;

@Getter
public class ProgramNode extends MultipleChildNode {
    public ProgramNode(List<Node> children) {
        super(new Position(1, 1), children);
    }

    @Override
    public String toString() {
        return "";
    }
}
