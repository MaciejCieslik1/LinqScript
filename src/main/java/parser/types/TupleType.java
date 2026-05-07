package parser.types;

import java.util.List;

public record TupleType(List<Type> elementTypes) implements Type {
    @Override
    public String getSignature() {
        StringBuilder types = new StringBuilder("Tuple<");

        for (Type elementType : elementTypes) {
            types.append(elementType.getSignature()).append(", ");
        }

        return "Tuple<" + types.substring(0, types.length() - 2) + ">";
    }
}
