package interpeter.interfaces;

import interpeter.values.RuntimeValue;

public interface Indexable {
    RuntimeValue get(RuntimeValue index);
}
