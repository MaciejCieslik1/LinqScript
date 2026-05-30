package interpeter.values;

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
    public boolean isInt() {
        return true;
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
