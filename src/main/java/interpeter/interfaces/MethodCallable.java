package interpeter.interfaces;

import interpeter.values.RuntimeValue;

import java.util.List;

public interface MethodCallable<T extends RuntimeValue> {
    RuntimeValue callMethod(T target, List<RuntimeValue> args);
}
