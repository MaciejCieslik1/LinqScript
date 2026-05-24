package interpeter.visitor.values;

import lombok.EqualsAndHashCode;
import lombok.Getter;

@Getter
@EqualsAndHashCode(callSuper = false)
public class LsFuncid extends RuntimeValue {
    private final String value;

    public LsFuncid(String value) {
        this.value = value;
    }

    @Override
    public String getTypeName() {
        return "funcid";
    }

    @Override
    public boolean isFuncid() {
        return true;
    }

    @Override
    public LsFuncid asFuncid() {
        return this;
    }

    @Override
    public String toString() {
        return value;
    }
}
