package interpeter.visitor.values;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class LsBool extends RuntimeValue {
    private final boolean value;

    public LsBool(boolean value) {
        this.value = value;
    }

    @Override
    public String getTypeName() {
        return "bool";
    }

    @Override
    public boolean asBool() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
