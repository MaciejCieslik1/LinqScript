package interpeter.values;

import interpeter.exceptions.values_exceptions.CollectionTypeError;
import interpeter.exceptions.values_exceptions.DuplicateKeyError;
import interpeter.exceptions.values_exceptions.KeyNotFoundError;
import interpeter.interfaces.Indexable;
import interpeter.interfaces.LsIterable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

@Getter
@EqualsAndHashCode(callSuper = false)
public class LsDict extends RuntimeValue implements Indexable, LsIterable {
    private final Map<RuntimeValue, RuntimeValue> map;
    private String keyType;
    private String valueType;

    public LsDict(Map<RuntimeValue, RuntimeValue> initialElements) {
        if (initialElements.isEmpty()) {
            this.keyType = "int";
            this.valueType = "int";
        }
        else {
            for (Map.Entry<RuntimeValue, RuntimeValue> entry : initialElements.entrySet()) {
                this.keyType = entry.getKey().getTypeName();
                this.valueType = entry.getValue().getTypeName();
                break;
            }
        }

        int calculatedCapacity = (int) Math.ceil(initialElements.size() / 0.75f) + 1;
        int finalCapacity = 16;

        while (finalCapacity < calculatedCapacity) {
            finalCapacity *= 2;
        }
        this.map = new HashMap<>(finalCapacity, 0.75f);

        for (Map.Entry<RuntimeValue, RuntimeValue> entry : initialElements.entrySet()) {
            this.add(entry.getKey(), entry.getValue());
        }
    }

    @Override
    public List<RuntimeValue> getElements() {
        return new ArrayList<>(map.keySet());
    }

    @Override
    public String getTypeName() {
        return "Dict<" + keyType + ", " + valueType + ">";
    }

    @Override
    public boolean isDict() {
        return true;
    }

    @Override
    public LsDict asDict() {
        return this;
    }

    public void add(RuntimeValue key, RuntimeValue value) {
        if (!key.getTypeName().equals(keyType) || !value.getTypeName().equals(valueType)) {
            throw new CollectionTypeError("Key or value does not have required type.");
        }
        if (map.containsKey(key)) {
            throw new DuplicateKeyError("Key already exists in dict: " + key);
        }
        map.put(key, value);
    }

    @Override
    public RuntimeValue get(RuntimeValue key) {
        if (!map.containsKey(key)) {
            throw new KeyNotFoundError("Key does not exist in dict: " + key);
        }
        return map.get(key);
    }

    public void set(RuntimeValue key, RuntimeValue value) {
        if (!value.getTypeName().equals(valueType)) {
            throw new CollectionTypeError("Incompatible assignment to dict value.");
        }
        map.put(key, value);
    }

    public void remove(RuntimeValue key) {
        if (!map.containsKey(key)) {
            throw new KeyNotFoundError("Key does not exist in dict: " + key);
        }
        map.remove(key);
    }

    public boolean hasKey(RuntimeValue key) {
        return map.containsKey(key);
    }

    public int size() {
        return map.size();
    }

    public LsList keys() {
        List<RuntimeValue> keysList = new ArrayList<>(map.keySet());
        return new LsList(keyType, keysList);
    }

    public LsList values() {
        List<RuntimeValue> valuesList = new ArrayList<>(map.values());
        return new LsList(valueType, valuesList);
    }

    public LsList items() {
        List<RuntimeValue> tuplesList = new ArrayList<>(getTuplesForSorting());

        return new LsList("Tuple<" + keyType + ", " + valueType + ">", tuplesList);
    }

    public List<LsTuple> getTuplesForSorting() {
        List<LsTuple> tuplesList = new ArrayList<>();
        List<String> tupleTypes = List.of(keyType, valueType);

        for (Map.Entry<RuntimeValue, RuntimeValue> entry : map.entrySet()) {
            List<RuntimeValue> tupleElements = List.of(entry.getKey(), entry.getValue());
            tuplesList.add(new LsTuple(tupleTypes, tupleElements));
        }
        return tuplesList;
    }

    @Override
    public String toString() {
        StringBuilder dict = new StringBuilder("{");
        int i = 0;
        for (Map.Entry<RuntimeValue, RuntimeValue> entry : map.entrySet()) {
            dict.append(entry.getKey().toString()).append(": ").append(entry.getValue().toString());
            if (i < map.size() - 1) {
                dict.append(", ");
            }
            i++;
        }
        dict.append("}");
        return dict.toString();
    }
}
