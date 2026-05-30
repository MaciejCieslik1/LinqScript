package interpeter.values;

import interpeter.exceptions.values_exceptions.IndexOutOfBoundError;
import interpeter.interfaces.Indexable;
import interpeter.interfaces.LsIterable;
import interpeter.interfaces.MethodCallable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.MethodCallNode;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Getter
@EqualsAndHashCode(callSuper = false)
public class LsTuple extends RuntimeValue implements Indexable, LsIterable {
    private final List<RuntimeValue> elements;
    private final List<String> types;
    private final Map<String, MethodCallable<LsTuple>> methods = Map.of(
            "size", (tuple, arguments) -> executeSize(arguments));

    public LsTuple(List<String> types, List<RuntimeValue> elements) {
        this.types = types;
        this.elements = new ArrayList<>(elements);
    }

    public LsTuple(List<RuntimeValue> elements) {
        this.elements = new ArrayList<>(elements);
        this.types = new ArrayList<>();

        for (RuntimeValue element : elements) {
            this.types.add(element.getTypeName());
        }
    }

    @Override
    public List<RuntimeValue> getElements() {
        return elements;
    }

    @Override
    public String getTypeName() {
        StringBuilder typeName = new StringBuilder("Tuple<");
        for (int i = 0; i < types.size(); i++) {
            typeName.append(types.get(i));
            if (i < types.size() - 1) {
                typeName.append(", ");
            }
        }
        typeName.append(">");
        return typeName.toString();
    }

    @Override
    public boolean isTuple() {
        return true;
    }

    @Override
    public LsTuple asTuple() {
        return this;
    }

    private RuntimeValue executeSize(List<RuntimeValue> arguments) {
        return new LsInt(size());
    }

    @Override
    public RuntimeValue get(RuntimeValue wrappedIndex) {
        int index = wrappedIndex.asInt();

        if (index < 0 || index >= elements.size()) {
            throw new IndexOutOfBoundError("Tuple index out of range: " + index);
        }
        return elements.get(index);
    }

    public void set(int index, RuntimeValue value) {
        if (index < 0 || index >= elements.size()) {
            throw new IndexOutOfBoundError("Tuple index out of range: " + index);
        }
        elements.set(index, value);
    }

    public int size() {
        return elements.size();
    }

    @Override
    public RuntimeValue callMethod(String methodName, List<RuntimeValue> arguments,
               MethodCallNode node, String filename) {
        MethodCallable<LsTuple> method = methods.get(methodName);

        if (method == null) {
            return super.callMethod(methodName, arguments, node, filename);
        }

        return method.callMethod(this, arguments);
    }

    @Override
    public String toString() {
        StringBuilder tuple = new StringBuilder("<");
        for (int i = 0; i < elements.size(); i++) {
            tuple.append(elements.get(i).toString());
            if (i < elements.size() - 1) {
                tuple.append(", ");
            }
        }
        tuple.append(">");
        return tuple.toString();
    }
}
