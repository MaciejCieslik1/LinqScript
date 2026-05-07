package parser.types;

public record PrimitiveType(String typeName) implements Type {
    @Override
    public String getSignature() {
        return typeName;
    }
}
