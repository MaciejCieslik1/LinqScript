package interpeter.values;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class LsFloat extends RuntimeValue {
    private final float value;

    public LsFloat(float value) {
        this.value = value;
    }

    @Override
    public boolean isFloat() {
        return true;
    }

    @Override
    public String getTypeName() {
        return "float";
    }

    @Override
    public float asFloat() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
