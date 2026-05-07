package parser.nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper = true)
public class ProgramNode extends Node {
    private final List<FunctionDefinitionNode> functions;

    public ProgramNode(List<FunctionDefinitionNode> functions) {
        super(new Position(1, 1));
        this.functions = functions;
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
