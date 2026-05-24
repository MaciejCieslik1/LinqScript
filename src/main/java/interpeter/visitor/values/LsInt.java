package interpeter.visitor.values;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class LsInt extends RuntimeValue {
    private final int value;

    public LsInt(int value) {
        this.value = value;
    }

    @Override
    public String getTypeName() {
        return "int";
    }

    @Override
    public int asInt() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
