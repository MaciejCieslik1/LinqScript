package parser.nodes.literal_nodes;

import interpeter.interfaces.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class FuncidLitNode extends LitNode<String>{
    public FuncidLitNode(Position position, String funcName) {
        super(position, funcName);
    }

    @Override
    public <T> T accept(Visitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return "funcid(" + getValue() + ")";
    }
}
