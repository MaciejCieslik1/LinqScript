package interpeter.visitor.values;

import interpeter.visitor.exceptions.values_exceptions.EmptyCollectionError;
import interpeter.visitor.exceptions.values_exceptions.IndexOutOfBoundError;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

@Getter
@EqualsAndHashCode(callSuper = false)
public class LsList extends RuntimeValue {
    private final List<RuntimeValue> elements;
    private final String type;

    public LsList(String type) {
        this.type = type;
        this.elements = new ArrayList<>(8);
    }

    public LsList(String type, List<RuntimeValue> elements) {
        this.type = type;
        this.elements = new ArrayList<>(Math.max(8, elements.size()));
        this.elements.addAll(elements);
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

    public RuntimeValue get(int index) {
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
