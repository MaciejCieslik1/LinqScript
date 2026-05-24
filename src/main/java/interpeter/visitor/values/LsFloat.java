package interpeter.visitor.values;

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
