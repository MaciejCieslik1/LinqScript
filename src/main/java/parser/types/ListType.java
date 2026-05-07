package parser.types;

public record ListType(Type elementType) implements Type {
    @Override
    public String getSignature() {
        return "List<" + elementType.getSignature() + ">";
    }
}