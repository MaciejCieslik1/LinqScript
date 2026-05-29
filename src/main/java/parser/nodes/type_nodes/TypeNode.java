package parser.nodes.type_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.Node;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public abstract class TypeNode extends Node {

    public TypeNode(Position position) {
        super(position);
    }
}
