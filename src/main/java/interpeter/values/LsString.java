package interpeter.values;

import interpeter.exceptions.values_exceptions.IndexOutOfBoundError;
import interpeter.interfaces.Indexable;
import interpeter.interfaces.MethodCallable;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.util.List;
import java.util.Map;

@Getter
public class LsString extends RuntimeValue implements Indexable {
    private char[] buffer;
    private int length;
    private final Map<String, MethodCallable<LsString>> methods = Map.of(
            "size", (string, arguments) -> executeSize(arguments));

    public LsString() {
        this.buffer = new char[32];
        this.length = 0;
    }

    public LsString(String initialValue) {
        this.length = initialValue.length();
        int capacity = Math.max(32, this.length);
        this.buffer = new char[capacity];

        initialValue.getChars(0, length, buffer, 0);
    }

    @Override
    public String getTypeName() {
        return "String";
    }

    @Override
    public boolean isString() {
        return true;
    }

    @Override
    public LsString asString() {
        return this;
    }

    private RuntimeValue executeSize(List<RuntimeValue> arguments) {
        return new LsInt(size());
    }

    public int size() {
        return length;
    }

    @Override
    public RuntimeValue get(RuntimeValue wrappedIndex) {
        int index = wrappedIndex.asInt();

        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundError("String index out of range");
        }
        return new LsChar(buffer[index]);
    }

    public void set(int index, char value) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundError("String index out of range");
        }
        buffer[index] = value;
    }

    public LsString concat(LsString other) {
        int newLength = length + other.length;
        int capacity = buffer.length;

        while (capacity < newLength) {
            capacity *= 2;
        }

        LsString result = new LsString();
        result.buffer = new char[capacity];
        result.length = newLength;

        System.arraycopy(buffer, 0, result.buffer, 0, length);
        System.arraycopy(other.buffer, 0, result.buffer, length, other.length);

        return result;
    }

    @Override
    public String toString() {
        return new String(buffer, 0, length);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) return true;
        if (object == null || getClass() != object.getClass()) return false;
        LsString other = (LsString) object;

        if (this.length != other.length) return false;
        for (int i = 0; i < length; i++) {
            if (this.buffer[i] != other.buffer[i]) return false;
        }
        return true;
    }
}
