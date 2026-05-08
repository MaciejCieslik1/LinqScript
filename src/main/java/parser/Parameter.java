package parser;

import parser.types.Type;

public record Parameter(Type type, String identifier) {

    public String getSignature() {
        return type.getSignature() + " " + identifier;
    }
}
