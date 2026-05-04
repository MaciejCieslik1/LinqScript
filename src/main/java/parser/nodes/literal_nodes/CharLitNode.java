package parser.nodes.literal_nodes;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class CharLitNode extends LitNode<Character> {

    public CharLitNode(Position position, char value) {
        super(position, value);
    }

    @Override
    public String toString() {
        return "";
    }
}

