package parser.types;

public record StringType() implements Type {
    @Override
    public String getSignature() {
        return "String";
    }
}
