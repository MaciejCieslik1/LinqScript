package interpeter.values;

import lombok.Getter;

@Getter
public class LsType extends RuntimeValue {
    private final String typeNameValue;

    public LsType(String typeNameValue) {
        this.typeNameValue = typeNameValue;
    }

    @Override
    public String getTypeName() {
        return this.typeNameValue;
    }
}