package parser.types;

public record DictType(Type keyType, Type valueType) implements Type {
    @Override
    public String getSignature() {
        return "Dict<" + keyType.getSignature() + ", " + valueType.getSignature() + ">";
    }
}
