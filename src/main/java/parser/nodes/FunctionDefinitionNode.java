package parser.nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.ExpressionNode;
import parser.nodes.expression_nodes.IdentifierNode;
import parser.nodes.type_nodes.TypeNode;
import source_reader.Position;

import java.util.List;

@Getter
@EqualsAndHashCode(callSuper=true)
public class FunctionDefinitionNode extends Node {
    private final TypeNode returnType;
    private final IdentifierNode name;
    private final List<ParameterNode> parameters;
    private final BlockNode body;
    public FunctionDefinitionNode(Position position, TypeNode returnType, IdentifierNode name,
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
        StringBuilder listRepresentation = new StringBuilder();
        for (ParameterNode parameter : parameters) {
            listRepresentation.append(parameter.toString()).append(", ");
        }
        if (parameters.size() < 2) {
            listRepresentation.append("[]");
        }
        return "FunctionDefinition(ReturnType(" + returnType.toString() + "), " +  name.toString() +
                ", Parameters([" + listRepresentation.substring(0, listRepresentation.length() - 2) +
                "]), Block(" + body.toString() + "))";
    }
}
