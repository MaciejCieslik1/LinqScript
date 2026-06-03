package interpeter.values;

import interpeter.exceptions.InvalidObjectToMethodCallError;
import lombok.EqualsAndHashCode;
import parser.nodes.expression_nodes.MethodCallNode;

import java.util.List;

@EqualsAndHashCode(callSuper=false)
public abstract class RuntimeValue {
    public abstract String getTypeName();

    public RuntimeValue callMethod(String methodName, List<RuntimeValue> arguments, MethodCallNode node,
            String filename) {
        throw new InvalidObjectToMethodCallError(filename, node.getPosition(),
                "Cannot call method '" + methodName + "' on object type: " + getTypeName());
    }

    public boolean isInt() {return false;}
    public boolean isFloat() {return false;}
    public boolean isBool() {return false;}
    public boolean isChar() {return false;}
    public boolean isString() {return false;}
    public boolean isFuncid() {return false;}
    public boolean isList() {return false;}
    public boolean isTuple() {return false;}
    public boolean isDict() {return false;}

    public int asInt() {throw new RuntimeException("Expected int type, received: " + getTypeName());}
    public float asFloat() {throw new RuntimeException("Expected float type, received: " + getTypeName());}
    public boolean asBool() {throw new RuntimeException("Expected bool type, received: " + getTypeName());}
    public char asChar() {throw new RuntimeException("Expected char type, received: " + getTypeName());}
    public LsString asString() {throw new RuntimeException("Expected String type, received: " + getTypeName());}
    public LsFuncid asFuncid() {throw new RuntimeException("Expected funcid type, received: " + getTypeName());}
    public LsList asList() {throw new RuntimeException("Expected List type, received: " + getTypeName());}
    public LsTuple asTuple() {throw new RuntimeException("Expected Tuple type, received: " + getTypeName());}
    public LsDict asDict() {throw new RuntimeException("Expected Dict type, received: " + getTypeName());}
}
