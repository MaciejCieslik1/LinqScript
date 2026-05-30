package interpeter.values;

import interpeter.exceptions.values_exceptions.CollectionTypeError;
import interpeter.exceptions.values_exceptions.DuplicateKeyError;
import interpeter.exceptions.values_exceptions.KeyNotFoundError;
import interpeter.interfaces.Indexable;
import interpeter.interfaces.LsIterable;
import interpeter.interfaces.MethodCallable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import parser.nodes.expression_nodes.MethodCallNode;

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
    private final Map<String, MethodCallable<LsDict>> methods = Map.of(
            "size", (dict, arguments) -> executeSize(arguments),
            "add",  (dict, arguments) -> executeAdd(arguments),
            "remove", (dict, arguments) -> executeRemove(arguments),
            "hasKey",  (dict, arguments) -> executeHasKey(arguments),
            "keys",  (dict, arguments) -> executeKeys(arguments),
            "values",  (dict, arguments) -> executeValues(arguments),
            "items",  (dict, arguments) -> executeItems(arguments)
    );

    public LsDict(String keyType, String valueType) {
        this.keyType = keyType;
        this.valueType = valueType;
        this.map = new HashMap<>(16, 0.75f);
    }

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

    @Override
    public RuntimeValue callMethod(String methodName, List<RuntimeValue> arguments,
               MethodCallNode node, String filename) {
        MethodCallable<LsDict> method = methods.get(methodName);

        if (method == null) {
            return super.callMethod(methodName, arguments, node, filename);
        }

        return method.callMethod(this, arguments);
    }

    private RuntimeValue executeSize(List<RuntimeValue> arguments) {
        return new LsInt(size());
    }

    private RuntimeValue executeAdd(List<RuntimeValue> arguments) {
        add(arguments.get(0), arguments.get(1));
        return null;
    }

    private RuntimeValue executeRemove(List<RuntimeValue> arguments) {
        remove(arguments.get(0));
        return null;
    }

    private RuntimeValue executeHasKey(List<RuntimeValue> arguments) {
        return new LsBool(hasKey(arguments.get(0)));
    }

    private RuntimeValue executeKeys(List<RuntimeValue> arguments) {
        return new LsList(keyType, List.of(keys()));
    }

    private RuntimeValue executeValues(List<RuntimeValue> arguments) {
        return new LsList(valueType, List.of(values()));
    }

    private RuntimeValue executeItems(List<RuntimeValue> arguments) {
        String type = "Tuple<" + keyType + ", " + valueType + ">";
        return new LsList(type, List.of(items()));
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
        if (!hasKey(key)) {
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

    public LsList sort(java.util.function.BiFunction<LsTuple, LsTuple, Boolean> comparator) {
        List<LsTuple> tuples = getTuplesForSorting();
        tuples.sort((tuple1, tuple2) -> comparator.apply(tuple1, tuple2) ? -1 : 1);
        return new LsList("Tuple<" + keyType + ", " + valueType + ">", new ArrayList<>(tuples));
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
