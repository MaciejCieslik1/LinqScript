package parser.nodes;

import interpeter.visitor.Visitor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import source_reader.Position;

@Getter
@EqualsAndHashCode(callSuper=true)
public class AggregateFunctionNode extends Node {
    public enum AggregateFunctionType {
        COUNT, SUM, MAX, MIN
    }

    private final AggregateFunctionType type;
    private final String columnName;

    public AggregateFunctionNode(Position position, AggregateFunctionType type, String columnName) {
        super(position);
        this.type = type;
        this.columnName = columnName;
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
