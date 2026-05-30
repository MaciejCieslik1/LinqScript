package interpeter.values;

import interpeter.exceptions.values_exceptions.EmptyCollectionError;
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
public class LsList extends RuntimeValue implements Indexable, LsIterable {
    private final List<RuntimeValue> elements;
    private final String type;
    private final Map<String, MethodCallable<LsList>> methods = Map.of(
            "size", (list, arguments) -> executeSize(arguments),
            "add",  (list, arguments) -> executeAdd(arguments),
            "insert", (list, arguments) -> executeInsert(arguments),
            "pop",  (list, arguments) -> executePop(arguments)
    );


    public LsList(String type, List<RuntimeValue> elements) {
        this.type = type;
        this.elements = new ArrayList<>(Math.max(8, elements.size()));
        this.elements.addAll(elements);
    }

    public LsList(List<RuntimeValue> elements) {
        this.type = determineElementType(elements);
        this.elements = new ArrayList<>(Math.max(8, elements.size()));
        this.elements.addAll(elements);
    }

    @Override
    public List<RuntimeValue> getElements() {
        return elements;
    }

    private String determineElementType(List<RuntimeValue> elements) {
        if (elements.isEmpty()) {
            return "int";
        }

        String firstType = elements.get(0).getTypeName();

        for (RuntimeValue element : elements) {
            if (!element.getTypeName().equals(firstType)) {
                throw new RuntimeException("Type mismatch inside list.");
            }
        }
        return firstType;
    }

    @Override
    public String getTypeName() {
        return "List<" + type + ">";
    }

    @Override
    public boolean isList() {
        return true;
    }

    @Override
    public LsList asList() {
        return this;
    }

    @Override
    public RuntimeValue callMethod(String methodName, List<RuntimeValue> arguments, MethodCallNode node,
               String filename) {
        MethodCallable<LsList> method = methods.get(methodName);

        if (method == null) {
            return super.callMethod(methodName, arguments, node, filename);
        }

        return method.callMethod(this, arguments);
    }

    private RuntimeValue executeSize(List<RuntimeValue> arguments) {
        return new LsInt(size());
    }

    private RuntimeValue executeAdd(List<RuntimeValue> arguments) {
        add(arguments.get(0));
        return null;
    }

    private RuntimeValue executeInsert(List<RuntimeValue> arguments) {
        RuntimeValue valueToInsert = arguments.get(0);
        int index = arguments.get(1).asInt();

        this.insert(valueToInsert, index);

        return null;
    }

    private RuntimeValue executePop(List<RuntimeValue> arguments) {
        if (arguments.isEmpty()) {
            return pop();
        }
        int index = arguments.get(0).asInt();
        return pop(index);
    }

    public void add(RuntimeValue value) {
        elements.add(value);
    }

    public void insert(RuntimeValue value, int index) {
        if (index < 0 || index > elements.size()) {
            throw new IndexOutOfBoundError("List index out of range: " + index);
        }
        elements.add(index, value);
    }

    public RuntimeValue pop(int index) throws EmptyCollectionError {
        if (elements.isEmpty()) {
            throw new EmptyCollectionError("List is empty");
        }
        if (index < 0 || index >= elements.size()) {
            throw new IndexOutOfBoundError("List index out of range: " + index);
        }

        return elements.remove(index);
    }

    public RuntimeValue pop() throws EmptyCollectionError {
        if (elements.isEmpty()) {
            throw new EmptyCollectionError("List is empty");
        }
        return elements.remove(elements.size() - 1);
    }

    public int size() {
        return elements.size();
    }

    @Override
    public RuntimeValue get(RuntimeValue wrappedIndex) {
        int index = wrappedIndex.asInt();

        if (index < 0 || index >= elements.size()) {
            throw new IndexOutOfBoundError("List index out of range: " + index);
        }
        return elements.get(index);
    }

    public RuntimeValue set(int index, RuntimeValue value) {
        if (index < 0 || index >= elements.size()) {
            throw new IndexOutOfBoundError("List index out of range: " + index);
        }
        return elements.set(index, value);
    }

    public String toString() {
        return elements.toString();
    }
}
