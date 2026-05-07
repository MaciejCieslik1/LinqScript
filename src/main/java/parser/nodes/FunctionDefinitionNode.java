package parser.nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.type_nodes.TypeNode;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class FunctionDefinitionNode extends Node {
    private final TypeNode returnType;
    private final String name;
    private final List<ParameterNode> parameters;
    private final BlockNode body;
    public FunctionDefinitionNode(Position position, TypeNode returnType, String name,
                                  List<ParameterNode> parameters, BlockNode body) {
        super(position);
        this.returnType = returnType;
        this.name = name;
        this.parameters = parameters;
        this.body = body;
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
