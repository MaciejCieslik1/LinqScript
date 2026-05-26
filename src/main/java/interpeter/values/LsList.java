package interpeter.values;

import interpeter.exceptions.values_exceptions.EmptyCollectionError;
import interpeter.exceptions.values_exceptions.IndexOutOfBoundError;
import interpeter.interfaces.Indexable;
import interpeter.interfaces.LsIterable;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
@EqualsAndHashCode(callSuper = false)
public class LsList extends RuntimeValue implements Indexable, LsIterable {
    private final List<RuntimeValue> elements;
    private final String type;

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
