package interpeter.values;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class LsChar extends RuntimeValue {
    private final char value;

    public LsChar(char value) {
        this.value = value;
    }

    @Override
    public boolean isChar() {
        return true;
    }

    @Override
    public String getTypeName() {
        return "char";
    }

    @Override
    public char asChar() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
