package interpeter.visitor.values;

public abstract class RuntimeValue {
    public abstract String getTypeName();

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
    public LsFuncid asFuncid() {throw new RuntimeException("Expected Funcid type, received: " + getTypeName());}
    public LsList asList() {throw new RuntimeException("Expected List type, received: " + getTypeName());}
    public LsTuple asTuple() {throw new RuntimeException("Expected Tuple type, received: " + getTypeName());}
    public LsDict asDict() {throw new RuntimeException("Expected Dict type, received: " + getTypeName());}
}
