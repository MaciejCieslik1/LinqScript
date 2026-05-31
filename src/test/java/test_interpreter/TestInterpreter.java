package test_interpreter;

import interpeter.Interpreter;
import interpeter.exceptions.*;
import interpeter.exceptions.symbol_table_exceptions.*;
import interpeter.values.*;
import lexer.TokenType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import parser.nodes.*;
import parser.nodes.expression_nodes.*;
import parser.nodes.expression_nodes.operators.*;
import parser.nodes.literal_nodes.*;
import parser.nodes.literal_nodes.complex.*;
import parser.nodes.statements_nodes.*;
import parser.nodes.type_nodes.*;
import source_reader.Position;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class TestInterpreter {

    private static final Position position = new Position(1, 1);

    private Interpreter interpreter;

    @BeforeEach
    void setUp() {
        interpreter = new Interpreter();
    }

    private void runWithHelper(FunctionDefinitionNode helper, StatementNode statementInMain) {
        BlockNode mainBody = new BlockNode(position, List.of(statementInMain));
        FunctionDefinitionNode main = new FunctionDefinitionNode(position, new PrimaryTypeNode(position, "void"),
                new IdentifierNode(position, "main"), List.of(), mainBody);
        ProgramNode program = new ProgramNode(List.of(helper, main));

        interpreter.interpret(program, "test");
    }

    private PrimaryTypeNode intType()    { return new PrimaryTypeNode(position, "int"); }
    private PrimaryTypeNode floatType()  { return new PrimaryTypeNode(position, "float"); }
    private PrimaryTypeNode boolType()   { return new PrimaryTypeNode(position, "bool"); }
    private PrimaryTypeNode charType()   { return new PrimaryTypeNode(position, "char"); }
    private PrimaryTypeNode stringType() { return new PrimaryTypeNode(position, "String"); }
    private PrimaryTypeNode voidType()   { return new PrimaryTypeNode(position, "void"); }
    private PrimaryTypeNode funcidType() { return new PrimaryTypeNode(position, "funcid"); }

    private IdentifierNode id(String name) { return new IdentifierNode(position, name); }

    private IntLitNode intLit(int value)     { return new IntLitNode(position, value); }
    private FloatLitNode floatLit(float value) { return new FloatLitNode(position, value); }
    private BoolLitNode boolLit(boolean value){ return new BoolLitNode(position, value); }
    private CharLitNode charLit(char value)   { return new CharLitNode(position, value); }
    private StringLitNode strLit(String value) { return new StringLitNode(position, value); }
    private FuncidLitNode funcidLit(String value) { return new FuncidLitNode(position, value); }

    private VariableDeclarationNode declare(TypeNode type, String name, ExpressionNode init) {
        return new VariableDeclarationNode(position, type, id(name), init);
    }

    private AdditiveExpressionNode add(ExpressionNode l, ExpressionNode r) {
        return new AdditiveExpressionNode(position, l, r, AdditiveOperator.PLUS);
    }
    private AdditiveExpressionNode sub(ExpressionNode l, ExpressionNode r) {
        return new AdditiveExpressionNode(position, l, r, AdditiveOperator.MINUS);
    }
    private MultiplicativeExpressionNode mul(ExpressionNode l, ExpressionNode r) {
        return new MultiplicativeExpressionNode(position, l, r, MultiplicativeOperator.MULTIPLICATION);
    }
    private MultiplicativeExpressionNode div(ExpressionNode l, ExpressionNode r) {
        return new MultiplicativeExpressionNode(position, l, r, MultiplicativeOperator.DIVISION);
    }
    private RelationalExpressionNode gt(ExpressionNode l, ExpressionNode r) {
        return new RelationalExpressionNode(position, l, r, RelationalOperator.GREATER);
    }
    private RelationalExpressionNode lt(ExpressionNode l, ExpressionNode r) {
        return new RelationalExpressionNode(position, l, r, RelationalOperator.LESS);
    }
    private RelationalExpressionNode eq(ExpressionNode l, ExpressionNode r) {
        return new RelationalExpressionNode(position, l, r, RelationalOperator.EQUAL);
    }
    private LogicalExpressionNode and(ExpressionNode l, ExpressionNode r) {
        return new LogicalExpressionNode(position, l, r, LogicalOperator.AND);
    }
    private LogicalExpressionNode or(ExpressionNode l, ExpressionNode r) {
        return new LogicalExpressionNode(position, l, r, LogicalOperator.OR);
    }

    private void runInMain(StatementNode statement) {
        BlockNode body = new BlockNode(position, List.of(statement));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), body);
        interpreter.interpret(new ProgramNode(List.of(main)), "test");
    }

    private void runWithHelpers(List<FunctionDefinitionNode> helpers, StatementNode statementInMain) {
        BlockNode mainBody = new BlockNode(position, List.of(statementInMain));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), mainBody);
        var all = new java.util.ArrayList<>(helpers);
        all.add(main);
        interpreter.interpret(new ProgramNode(all), "test");
    }

    @Test
    public void visitIntLitReturnsLsInt() {
        RuntimeValue result = interpreter.visit(intLit(1));

        assertTrue(result.isInt());

        assertEquals(1, result.asInt());
    }

    @Test
    public void visitFloatLitReturnsLsFloat() {
        RuntimeValue result = interpreter.visit(floatLit(3.14f));

        assertTrue(result.isFloat());

        assertEquals(3.14f, result.asFloat(), 0.0001f);
    }

    @Test
    public void visitBoolLitReturnsLsBool() {
        RuntimeValue result = interpreter.visit(boolLit(true));

        assertTrue(result.isBool());

        assertTrue(result.asBool());
    }

    @Test
    public void visitCharLitReturnsLsChar() {
        RuntimeValue result = interpreter.visit(charLit('a'));

        assertTrue(result.isChar());

        assertEquals('a', result.asChar());
    }

    @Test
    public void visitStringLitReturnsLsString() {
        RuntimeValue result = interpreter.visit(strLit("hello"));

        assertTrue(result.isString());

        assertEquals("hello", result.asString().toString());
    }

    @Test
    public void visitFuncidLitReturnsLsFuncid() {
        RuntimeValue result = interpreter.visit(new FuncidLitNode(position, "myFunc"));

        assertTrue(result.isFuncid());

        assertEquals("myFunc", result.asFuncid().getValue());
    }

    @Test
    public void visitAdditiveIntPlus() {
        AdditiveExpressionNode node = new AdditiveExpressionNode(position, intLit(4), intLit(3),
                AdditiveOperator.PLUS);
        RuntimeValue result = interpreter.visit(node);

        assertTrue(result.isInt());
        assertEquals(7, result.asInt());
    }

    @Test
    public void visitAdditiveIntMinus() {
        AdditiveExpressionNode node = new AdditiveExpressionNode(position, intLit(10), intLit(4),
                AdditiveOperator.MINUS);
        RuntimeValue result = interpreter.visit(node);

        assertEquals(6, result.asInt());
    }

    @Test
    public void visitAdditiveFloatPlus() {
        AdditiveExpressionNode node = new AdditiveExpressionNode(position, floatLit(1.5f),
                floatLit(2.5f), AdditiveOperator.PLUS);

        RuntimeValue result = interpreter.visit(node);

        assertTrue(result.isFloat());
        assertEquals(4.0f, result.asFloat(), 0.0001f);
    }

    @Test
    public void visitAdditiveStringConcat() {
        AdditiveExpressionNode node = new AdditiveExpressionNode(
                position, strLit("aaa"), strLit("bbb"), AdditiveOperator.PLUS);
        RuntimeValue result = interpreter.visit(node);

        assertTrue(result.isString());
        assertEquals("aaabbb", result.asString().toString());
    }

    @Test
    public void visitAdditiveInvalidIntPlusFloatTypeMismatch() {
        AdditiveExpressionNode node = new AdditiveExpressionNode(
                position, intLit(1), floatLit(2.0f), AdditiveOperator.PLUS);

        assertThrows(TypeMismatchError.class, () -> interpreter.visit(node));
    }

    @Test
    public void visitAdditiveInvalidIntMinusFloatTypeMismatch() {
        AdditiveExpressionNode node = new AdditiveExpressionNode(
                position, intLit(5), floatLit(1.0f), AdditiveOperator.MINUS);

        assertThrows(TypeMismatchError.class, () -> interpreter.visit(node));
    }

    @Test
    public void visitMultiplicativeIntMul() {
        MultiplicativeExpressionNode node = new MultiplicativeExpressionNode(
                position, intLit(4), intLit(3), MultiplicativeOperator.MULTIPLICATION);
        RuntimeValue result = interpreter.visit(node);

        assertEquals(12, result.asInt());
    }

    @Test
    public void visitMultiplicativeIntDiv() {
        MultiplicativeExpressionNode node = new MultiplicativeExpressionNode(
                position, intLit(12), intLit(4), MultiplicativeOperator.DIVISION);
        RuntimeValue result = interpreter.visit(node);

        assertEquals(3, result.asInt());
    }

    @Test
    public void visitMultiplicativeFloatMul() {
        MultiplicativeExpressionNode node = new MultiplicativeExpressionNode(
                position, floatLit(2.0f), floatLit(3.0f), MultiplicativeOperator.MULTIPLICATION);
        RuntimeValue result = interpreter.visit(node);

        assertEquals(6.0f, result.asFloat(), 0.0001f);
    }

    @Test
    public void visitMultiplicativeFloatDiv() {
        MultiplicativeExpressionNode node = new MultiplicativeExpressionNode(
                position, floatLit(9.0f), floatLit(3.0f), MultiplicativeOperator.DIVISION);
        RuntimeValue result = interpreter.visit(node);

        assertEquals(3.0f, result.asFloat(), 0.0001f);
    }

    @Test
    public void visitMultiplicativeInvalidDivisionByZeroInt() {
        MultiplicativeExpressionNode node = new MultiplicativeExpressionNode(
                position, intLit(5), intLit(0), MultiplicativeOperator.DIVISION);

        assertThrows(DivisionByZeroError.class, () -> interpreter.visit(node));
    }

    @Test
    public void visitMultiplicativeInvalidDivisionByZeroFloatThrows() {
        MultiplicativeExpressionNode node = new MultiplicativeExpressionNode(
                position, floatLit(5.0f), floatLit(0.0f), MultiplicativeOperator.DIVISION);

        assertThrows(DivisionByZeroError.class, () -> interpreter.visit(node));
    }

    @Test
    public void visitMultiplicativeInvalidIntFloatMismatchThrows() {
        MultiplicativeExpressionNode node = new MultiplicativeExpressionNode(
                position, intLit(2), floatLit(3.0f), MultiplicativeOperator.MULTIPLICATION);

        assertThrows(TypeMismatchError.class, () -> interpreter.visit(node));
    }

    @Test
    public void visitUnaryNegateInt() {
        UnaryExpressionNode node = new UnaryExpressionNode(position, intLit(5));
        RuntimeValue result = interpreter.visit(node);

        assertEquals(-5, result.asInt());
    }

    @Test
    public void visitUnaryNegateFloat() {
        UnaryExpressionNode node = new UnaryExpressionNode(position, floatLit(3.0f));
        RuntimeValue result = interpreter.visit(node);

        assertEquals(-3.0f, result.asFloat(), 0.0001f);
    }

    @Test
    public void visitUnaryNegateBoolFlips() {
        UnaryExpressionNode node = new UnaryExpressionNode(position, boolLit(true));
        RuntimeValue result = interpreter.visit(node);

        assertFalse(result.asBool());
    }

    @Test
    public void visitUnaryInvalidOnStringThrowsTypeMismatch() {
        UnaryExpressionNode node = new UnaryExpressionNode(position, strLit("test"));
        assertThrows(TypeMismatchError.class, () -> interpreter.visit(node));
    }

    @Test
    public void visitRelationalGreaterTrue() {
        RelationalExpressionNode node = new RelationalExpressionNode(
                position, intLit(3), intLit(1), RelationalOperator.GREATER);

        assertTrue(interpreter.visit(node).asBool());
    }

    @Test
    public void visitRelationalGreaterFalse() {
        RelationalExpressionNode node = new RelationalExpressionNode(
                position, intLit(1), intLit(3), RelationalOperator.GREATER);

        assertFalse(interpreter.visit(node).asBool());
    }

    @Test
    public void visitRelationalLessTrue() {
        RelationalExpressionNode node = new RelationalExpressionNode(
                position, intLit(1), intLit(3), RelationalOperator.LESS);

        assertTrue(interpreter.visit(node).asBool());
    }

    @Test
    public void visitRelationalEqualTrue() {
        RelationalExpressionNode node = new RelationalExpressionNode(
                position, intLit(2), intLit(2), RelationalOperator.EQUAL);

        assertTrue(interpreter.visit(node).asBool());
    }

    @Test
    public void visitRelationalEqualFalse() {
        RelationalExpressionNode node = new RelationalExpressionNode(
                position, intLit(2), intLit(3), RelationalOperator.EQUAL);

        assertFalse(interpreter.visit(node).asBool());
    }

    @Test
    public void visitRelationalNotEqualTrue() {
        RelationalExpressionNode node = new RelationalExpressionNode(
                position, intLit(2), intLit(3), RelationalOperator.NOT_EQUAL);

        assertTrue(interpreter.visit(node).asBool());
    }

    @Test
    public void visitRelationalLessEqualTrue() {
        RelationalExpressionNode node = new RelationalExpressionNode(
                position, intLit(2), intLit(2), RelationalOperator.LESS_EQUAL);

        assertTrue(interpreter.visit(node).asBool());
    }

    @Test
    public void visitRelationalGreaterEqualTrue() {
        RelationalExpressionNode node = new RelationalExpressionNode(
                position, intLit(3), intLit(2), RelationalOperator.GREATER_EQUAL);

        assertTrue(interpreter.visit(node).asBool());
    }

    @Test
    public void visitRelationalInvalidIntFloatMismatchThrows() {
        RelationalExpressionNode node = new RelationalExpressionNode(
                position, intLit(1), floatLit(2.0f), RelationalOperator.GREATER);

        assertThrows(TypeMismatchError.class, () -> interpreter.visit(node));
    }

    @Test
    public void visitLogicalAndBothTrue() {
        LogicalExpressionNode node = new LogicalExpressionNode(
                position, boolLit(true), boolLit(true), LogicalOperator.AND);

        assertTrue(interpreter.visit(node).asBool());
    }

    @Test
    public void visitLogicalAndLeftFalseShortCircuits() {
        LogicalExpressionNode node = new LogicalExpressionNode(
                position, boolLit(false), boolLit(true), LogicalOperator.AND);

        assertFalse(interpreter.visit(node).asBool());
    }

    @Test
    public void visitLogicalOrLeftTrue() {
        LogicalExpressionNode node = new LogicalExpressionNode(
                position, boolLit(true), boolLit(false), LogicalOperator.OR);

        assertTrue(interpreter.visit(node).asBool());
    }

    @Test
    public void visitLogicalOrBothFalse() {
        LogicalExpressionNode node = new LogicalExpressionNode(
                position, boolLit(false), boolLit(false), LogicalOperator.OR);

        assertFalse(interpreter.visit(node).asBool());
    }

    @Test
    public void visitLogicalInvalidNonBoolLeftTypeMismatch() {
        LogicalExpressionNode node = new LogicalExpressionNode(
                position, intLit(1), boolLit(true), LogicalOperator.AND);

        assertThrows(TypeMismatchError.class, () -> interpreter.visit(node));
    }

    @Test
    public void visitLogicalInvalidNonBoolRightTypeMismatch() {
        LogicalExpressionNode node = new LogicalExpressionNode(
                position, boolLit(true), intLit(1), LogicalOperator.AND);
        assertThrows(TypeMismatchError.class, () -> interpreter.visit(node));
    }

    @Test
    public void visitVariableDeclarationInt() {
        runInMain(declare(intType(), "x", intLit(7)));
    }

    @Test
    public void visitVariableDeclarationFloat() {
        runInMain(declare(floatType(), "x", floatLit(1.5f)));
    }

    @Test
    public void visitVariableDeclarationBool() {
        runInMain(declare(boolType(), "x", boolLit(false)));
    }

    @Test
    public void visitVariableDeclarationChar() {
        runInMain(declare(charType(), "c", charLit('k')));
    }

    @Test
    public void visitVariableDeclarationString() {
        runInMain(declare(stringType(), "s", strLit("hi")));
    }

    @Test
    public void visitVariableDeclarationFuncid() {
        runInMain(declare(funcidType(), "label", funcidLit("main")));
    }


    @Test
    public void visitVariableDeclarationInvalidTypeMismatchIntFloat() {
        VariableDeclarationNode node = declare(intType(), "x", floatLit(1.5f));

        assertThrows(TypeMismatchError.class, () -> runInMain(node));
    }

    @Test
    public void visitVariableDeclarationInvalidTypeMismatchBoolInt() {
        VariableDeclarationNode node = declare(boolType(), "x", intLit(1));

        assertThrows(TypeMismatchError.class, () -> runInMain(node));
    }

    @Test
    public void visitVariableDeclarationInvalidTypeMismatchStringInt() {
        VariableDeclarationNode node = declare(stringType(), "x", intLit(5));

        assertThrows(TypeMismatchError.class, () -> runInMain(node));
    }

    @Test
    public void visitVariableDeclarationInvalidRedeclarationThrows() {
        BlockNode body = new BlockNode(position, List.of(
                declare(intType(), "x", intLit(1)),
                declare(intType(), "x", intLit(2))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), body);
        ProgramNode program = new ProgramNode(List.of(main));

        assertThrows(VariableRedefinitionError.class,
                () -> interpreter.interpret(program, "test"));
    }

    @Test
    public void visitIdentifierReadsCorrectValue() {
        BlockNode body = new BlockNode(position, List.of(
                declare(intType(), "x", intLit(5)),
                declare(intType(), "y", id("x"))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), body);
        ProgramNode program = new ProgramNode(List.of(main));
        assertDoesNotThrow(() -> interpreter.interpret(program, "test"));
    }

    @Test
    public void visitAssignmentUpdatesVariable() {
        BlockNode body = new BlockNode(position, List.of(
                declare(intType(), "x", intLit(1)),
                new AssignmentNode(position, id("x"), intLit(2))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), body);
        ProgramNode program = new ProgramNode(List.of(main));

        assertDoesNotThrow(() -> interpreter.interpret(program, "test"));
    }

    @Test
    public void visitAssignmentInvalidUndeclaredVariableThrows() {
        AssignmentNode node = new AssignmentNode(position, id("missing"), intLit(5));

        assertThrows(UndeclaredVariableError.class, () -> runInMain(node));
    }

    @Test
    public void visitAssignmentListIndex() {
        ListNode listNode = new ListNode(position, List.of(intLit(10), intLit(20)));
        BlockNode body = new BlockNode(position, List.of(
                new VariableDeclarationNode(position,
                    new ListTypeNode(position, intType()), id("x"), listNode),
                new AssignmentNode(position,
                    new IndexCallNode(position, id("x"), intLit(0)), intLit(99))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), body);
        ProgramNode program = new ProgramNode(List.of(main));

        assertDoesNotThrow(() -> interpreter.interpret(program, "test"));
    }

    @Test
    public void visitListNodeReturnsLsList() {
        ListNode node = new ListNode(position, List.of(intLit(1), intLit(2), intLit(3)));
        RuntimeValue result = interpreter.visit(node);

        assertInstanceOf(LsList.class, result);
    }

    @Test
    public void visitIndexCallOnListReturnsElement() {
        ListNode listNode = new ListNode(position, List.of(intLit(10), intLit(20)));
        IndexCallNode index = new IndexCallNode(position, listNode, intLit(1));
        RuntimeValue result = interpreter.visit(index);

        assertEquals(20, result.asInt());
    }

    @Test
    public void visitIndexInvalidCallOnNonIndexableThrows() {
        IndexCallNode node = new IndexCallNode(position, intLit(5), intLit(0));
        assertThrows(InvalidObjectToIndexError.class, () -> interpreter.visit(node));
    }

    @Test
    public void visitTupleNodeReturnsLsTuple() {
        TupleNode node = new TupleNode(position, List.of(intLit(1), strLit("a")));
        RuntimeValue result = interpreter.visit(node);

        assertInstanceOf(LsTuple.class, result);
    }

    @Test
    public void visitIndexCallOnTupleReturnsElement() {
        TupleNode tupleNode = new TupleNode(position, List.of(intLit(42), strLit("hi")));
        IndexCallNode index = new IndexCallNode(position, tupleNode, intLit(0));
        RuntimeValue result = interpreter.visit(index);

        assertEquals(42, result.asInt());
    }

    @Test
    public void visitDictNodeReturnsLsDict() {
        DictNode node = new DictNode(position, List.of(strLit("a")), List.of(intLit(1)));
        RuntimeValue result = interpreter.visit(node);

        assertInstanceOf(LsDict.class, result);
    }

    @Test
    public void visitIndexCallOnDictReturnsValue() {
        DictNode dictNode = new DictNode(position,
                List.of(strLit("key")), List.of(intLit(99)));
        IndexCallNode index = new IndexCallNode(position, dictNode, strLit("key"));
        RuntimeValue result = interpreter.visit(index);

        assertEquals(99, result.asInt());
    }

    @Test
    public void visitMethodCallSizeOnList() {
        ListNode listNode = new ListNode(position, List.of(intLit(1), intLit(2), intLit(3)));
        MethodCallNode methodCall = new MethodCallNode(
                position, listNode, id("size"), List.of());
        RuntimeValue result = interpreter.visit(methodCall);

        assertEquals(3, result.asInt());
    }

    @Test
    public void visitMethodCallInvalidOnNonObjectThrows() {
        MethodCallNode node = new MethodCallNode(position, intLit(5), id("size"), List.of());
        assertThrows(InvalidObjectToMethodCallError.class, () -> interpreter.visit(node));
    }

    @Test
    public void visitFunctionCallNoArgsReturnsValue() {
        BlockNode helperBody = new BlockNode(position, List.of(
                new ReturnStatementNode(position, intLit(42))));
        FunctionDefinitionNode helper = new FunctionDefinitionNode(
                position, intType(), id("getNum"), List.of(), helperBody);

        FunctionCallNode call = new FunctionCallNode(position, id("getNum"), List.of());

        runWithHelper(helper, declare(intType(), "x", call));
    }

    @Test
    public void visitFunctionCallWithArgsReturnsSum() {
        ParameterNode paramA = new ParameterNode(position, intType(), id("a"));
        ParameterNode paramB = new ParameterNode(position, intType(), id("b"));
        AdditiveExpressionNode sum = new AdditiveExpressionNode(
                position, id("a"), id("b"), AdditiveOperator.PLUS);
        BlockNode helperBody = new BlockNode(position, List.of(new ReturnStatementNode(position, sum)));
        FunctionDefinitionNode helper = new FunctionDefinitionNode(
                position, intType(), id("add"), List.of(paramA, paramB), helperBody);

        FunctionCallNode call = new FunctionCallNode(
                position, id("add"), List.of(intLit(3), intLit(4)));

        runWithHelper(helper, declare(intType(), "x", call));
    }

    @Test
    public void visitFunctionCallInvalidWrongArgCount() {
        ParameterNode paramA = new ParameterNode(position, intType(), id("a"));
        ParameterNode paramB = new ParameterNode(position, intType(), id("b"));
        AdditiveExpressionNode sum = new AdditiveExpressionNode(
                position, id("a"), id("b"), AdditiveOperator.PLUS);
        BlockNode helperBody = new BlockNode(position, List.of(new ReturnStatementNode(position, sum)));
        FunctionDefinitionNode helper = new FunctionDefinitionNode(
                position, intType(), id("add"), List.of(paramA, paramB), helperBody);

        FunctionCallNode call = new FunctionCallNode(position, id("add"), List.of(intLit(1)));

        assertThrows(InvalidFunctionCallArgumentNumberError.class,
                () -> runWithHelper(helper, declare(intType(), "x", call)));
    }

    @Test
    public void visitFunctionCallInvalidUndeclaredFunction() {
        FunctionCallNode call = new FunctionCallNode(position, id("invalid"), List.of());

        assertThrows(UndeclaredFunctionError.class,
                () -> runInMain(declare(intType(), "x", call)));
    }

    @Test
    public void visitFunctionInvalidRedeclaration() {
        BlockNode emptyBody = new BlockNode(position, List.of());
        FunctionDefinitionNode fn1 = new FunctionDefinitionNode(
                position, voidType(), id("test"), List.of(), emptyBody);
        FunctionDefinitionNode fn2 = new FunctionDefinitionNode(
                position, voidType(), id("test"), List.of(), emptyBody);
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), emptyBody);
        ProgramNode program = new ProgramNode(List.of(fn1, fn2, main));

        assertThrows(FunctionAlreadyDeclaredError.class,
                () -> interpreter.interpret(program, "test"));
    }

    @Test
    public void visitInvalidMissingMainFunction() {
        BlockNode emptyBody = new BlockNode(position, List.of());
        FunctionDefinitionNode helper = new FunctionDefinitionNode(
                position, voidType(), id("helper"), List.of(), emptyBody);
        ProgramNode program = new ProgramNode(List.of(helper));


        assertThrows(UndeclaredFunctionError.class,
                () -> interpreter.interpret(program, "test"));
    }

    @Test
    public void visitIfTrueBranchExecuted() {
        BlockNode body = new BlockNode(position, List.of(
                declare(intType(), "x", intLit(0)),
                new IfStatementNode(position,
                        boolLit(true),
                        new BlockNode(position, List.of(new AssignmentNode(position, id("x"), intLit(1)))),
                        List.of(), List.of(), new BlockNode(position, List.of()))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), body);
        ProgramNode program = new ProgramNode(List.of(main));

        assertDoesNotThrow(() -> interpreter.interpret(program, "test"));
    }

    @Test
    public void visitIfFalseElseBranchExecuted() {
        BlockNode body = new BlockNode(position, List.of(
                declare(intType(), "x", intLit(0)),
                new IfStatementNode(position,
                        boolLit(false),
                        new BlockNode(position, List.of(new AssignmentNode(position, id("x"), intLit(1)))),
                        List.of(), List.of(),
                        new BlockNode(position, List.of(new AssignmentNode(position, id("x"), intLit(2)))))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), body);
        ProgramNode program = new ProgramNode(List.of(main));

        assertDoesNotThrow(() -> interpreter.interpret(program, "test"));
    }

    @Test
    public void visitIfNonBoolConditionThrows() {
        IfStatementNode ifNode = new IfStatementNode(
                position, intLit(1),
                new BlockNode(position, List.of()),
                List.of(), List.of(),
                new BlockNode(position, List.of()));

        assertThrows(TypeMismatchError.class, () -> runInMain(ifNode));
    }

    @Test
    public void visitIfElifConditionExecuted() {
        BlockNode body = new BlockNode(position, List.of(
                declare(intType(), "x", intLit(2)),
                new IfStatementNode(position,
                        new RelationalExpressionNode(position, id("x"), intLit(1), RelationalOperator.EQUAL),
                        new BlockNode(position, List.of(new AssignmentNode(position, id("x"), intLit(10)))),
                        List.of(new RelationalExpressionNode(position, id("x"), intLit(2), RelationalOperator.EQUAL)),
                        List.of(new BlockNode(position, List.of(new AssignmentNode(position, id("x"), intLit(20))))),
                        new BlockNode(position, List.of()))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), body);
        ProgramNode program = new ProgramNode(List.of(main));

        assertDoesNotThrow(() -> interpreter.interpret(program, "test"));
    }

    @Test
    public void visitWhileInvalidNonBoolCondition() {
        WhileStatementNode whileNode = new WhileStatementNode(
                position, intLit(1), new BlockNode(position, List.of()));

        assertThrows(TypeMismatchError.class, () -> runInMain(whileNode));
    }

    @Test
    public void visitForEachIteratesOverList() {
        ListNode listNode = new ListNode(position, List.of(intLit(1), intLit(2), intLit(3)));
        BlockNode body = new BlockNode(position, List.of(
                new VariableDeclarationNode(position,
                        new ListTypeNode(position, intType()), id("nums"), listNode),
                new ForEachStatementNode(position,
                        intType(), id("n"), id("nums"),
                        new BlockNode(position, List.of()))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), body);
        ProgramNode program = new ProgramNode(List.of(main));

        assertDoesNotThrow(() -> interpreter.interpret(program, "test"));
    }

    @Test
    public void innerScopeInvalidVariableNotVisibleOutside() {
        BlockNode body = new BlockNode(position, List.of(
                new IfStatementNode(position,
                        boolLit(true),
                        new BlockNode(position, List.of(declare(intType(), "inner", intLit(1)))),
                        List.of(), List.of(), new BlockNode(position, List.of())),
                declare(intType(), "y", id("inner"))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), body);
        ProgramNode program = new ProgramNode(List.of(main));

        assertThrows(UndeclaredVariableError.class,
                () -> interpreter.interpret(program, "test"));
    }

    @Test
    public void outerVariableVisibleInInnerScope() {
        BlockNode body = new BlockNode(position, List.of(
                declare(intType(), "x", intLit(1)),
                new IfStatementNode(position,
                        boolLit(true),
                        new BlockNode(position, List.of(declare(intType(), "y", id("x")))),
                        List.of(), List.of(), new BlockNode(position, List.of()))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), body);
        ProgramNode program = new ProgramNode(List.of(main));

        assertDoesNotThrow(() -> interpreter.interpret(program, "test"));
    }

    @Test
    public void visitToIntFromChar() {
        FunctionCallNode call = new FunctionCallNode(position, id("toInt"), List.of(charLit('3')));
        RuntimeValue result = interpreter.visit(call);

        assertEquals(3, result.asInt());
    }

    @Test
    public void visitToIntFromFloat() {
        FunctionCallNode call = new FunctionCallNode(position, id("toInt"), List.of(floatLit(2.9f)));
        RuntimeValue result = interpreter.visit(call);

        assertEquals(2, result.asInt());
    }

    @Test
    public void visitToIntFromInvalidString() {
        FunctionCallNode call = new FunctionCallNode(position, id("toInt"), List.of(strLit("abc")));

        assertThrows(TypeMismatchError.class, () -> interpreter.visit(call));
    }

    @Test
    public void visitToFloatFromInt() {
        FunctionCallNode call = new FunctionCallNode(position, id("toFloat"), List.of(intLit(3)));
        RuntimeValue result = interpreter.visit(call);

        assertEquals(3.0f, result.asFloat(), 0.0001f);
    }

    @Test
    public void visitToStringFromInt() {
        FunctionCallNode call = new FunctionCallNode(position, id("toString"), List.of(intLit(42)));
        RuntimeValue result = interpreter.visit(call);

        assertEquals("42", result.asString().toString());
    }

    @Test
    public void visitToCharFromInt() {
        FunctionCallNode call = new FunctionCallNode(position, id("toChar"), List.of(intLit(5)));
        RuntimeValue result = interpreter.visit(call);

        assertEquals('5', result.asChar());
    }

    @Test
    public void visitToCharInvalidFromMultiCharString() {
        FunctionCallNode call = new FunctionCallNode(position, id("toChar"), List.of(strLit("ab")));

        assertThrows(TypeMismatchError.class, () -> interpreter.visit(call));
    }

    @Test
    public void visitToBoolFromTrueString() {
        FunctionCallNode call = new FunctionCallNode(position, id("toBool"), List.of(strLit("true")));
        RuntimeValue result = interpreter.visit(call);

        assertTrue(result.asBool());
    }

    @Test
    public void visitToBoolFromFalseString() {
        FunctionCallNode call = new FunctionCallNode(position, id("toBool"), List.of(strLit("false")));
        RuntimeValue result = interpreter.visit(call);

        assertFalse(result.asBool());
    }

    @Test
    public void visitToBoolFromInvalidString() {
        FunctionCallNode call = new FunctionCallNode(position, id("toBool"), List.of(strLit("yes")));

        assertThrows(TypeMismatchError.class, () -> interpreter.visit(call));
    }

    @Test
    public void visitToFuncidFromValidName() {
        BlockNode emptyBody = new BlockNode(position, List.of());
        FunctionDefinitionNode helper = new FunctionDefinitionNode(
                position, voidType(), id("helper"), List.of(), emptyBody);
        FunctionDefinitionNode main = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), emptyBody);
        ProgramNode program = new ProgramNode(List.of(helper, main));
        interpreter.interpret(program, "test");

        FunctionCallNode call = new FunctionCallNode(
                position, id("toFuncid"), List.of(strLit("helper")));
        RuntimeValue result = interpreter.visit(call);

        assertTrue(result.isFuncid());
    }

    @Test
    public void visitToFuncidInvalidFromUnknownName() {
        FunctionCallNode call = new FunctionCallNode(
                position, id("toFuncid"), List.of(strLit("nobody")));

        assertThrows(TypeMismatchError.class, () -> interpreter.visit(call));
    }

    private DictNode gradeDict() {
        return new DictNode(position,
                List.of(strLit("Alice"), strLit("Bob")),
                List.of(intLit(5), intLit(3)));
    }

    @Test
    public void visitLinqQueryReturnsFilteredList() {

        OrderByNode orderBy = new OrderByNode(position, id("value"), true);
        ExpressionListNode selectResult = new ExpressionListNode(
                position, List.of(id("key"), id("value")));
        RelationalExpressionNode condition = new RelationalExpressionNode(
                position, id("value"), intLit(3), RelationalOperator.GREATER);
        LinqQueryNode query = new LinqQueryNode(
                position, id("key"), id("value"),
                gradeDict(), condition, orderBy, true, intLit(1), selectResult);

        RuntimeValue result = interpreter.visit(query);

        assertInstanceOf(LsList.class, result);
    }

    @Test
    public void visitLinqQueryInvalidOnNonDictThrows() {
        ListNode notADict = new ListNode(position, List.of(intLit(1)));
        OrderByNode orderBy = new OrderByNode(position, id("key"), true);
        ExpressionListNode select = new ExpressionListNode(position, List.of(id("key")));
        LinqQueryNode query = new LinqQueryNode(
                position, id("key"), id("value"),
                notADict, null, orderBy, true, intLit(1), select);

        assertThrows(LinqTypeError.class, () -> interpreter.visit(query));
    }

    @Test
    public void visitLinqAggregateCount() {
        AggregateFunctionNode aggregate = new AggregateFunctionNode(
                position, TokenType.T_COUNT, id("value"));
        LinqQueryNode query = new LinqQueryNode(
                position, id("key"), id("value"),
                gradeDict(), null, null, true, null, aggregate);
        RuntimeValue result = interpreter.visit(query);

        assertEquals(2, result.asInt());
    }

    @Test
    public void visitLinqAggregateSum() {
        AggregateFunctionNode aggregate = new AggregateFunctionNode(
                position, TokenType.T_SUM, id("value"));
        LinqQueryNode query = new LinqQueryNode(
                position, id("key"), id("value"),
                gradeDict(), null, null, true, null, aggregate);
        RuntimeValue result = interpreter.visit(query);

        assertEquals(8, result.asInt());
    }

    @Test
    public void visitLinqAggregateMax() {
        AggregateFunctionNode aggregate = new AggregateFunctionNode(
                position, TokenType.T_MAX, id("value"));
        LinqQueryNode query = new LinqQueryNode(
                position, id("key"), id("value"),
                gradeDict(), null, null, true, null, aggregate);
        RuntimeValue result = interpreter.visit(query);

        assertEquals(5, result.asInt());
    }

    @Test
    public void visitLinqAggregateMin() {
        AggregateFunctionNode aggregate = new AggregateFunctionNode(
                position, TokenType.T_MIN, id("value"));
        LinqQueryNode query = new LinqQueryNode(
                position, id("key"), id("value"),
                gradeDict(), null, null, true, null, aggregate);
        RuntimeValue result = interpreter.visit(query);

        assertEquals(3, result.asInt());
    }

    @Test
    public void visitLinqAggregateSumInvalidOnStringColumn() {
        DictNode stringDict = new DictNode(position,
                List.of(strLit("a"), strLit("b")),
                List.of(strLit("x"), strLit("y")));
        AggregateFunctionNode aggregate = new AggregateFunctionNode(
                position, TokenType.T_SUM, id("value"));
        LinqQueryNode query = new LinqQueryNode(
                position, id("key"), id("value"),
                stringDict, null, null, true, null, aggregate);

        assertThrows(LinqTypeError.class, () -> interpreter.visit(query));
    }

    @Test
    public void multiPartExprAddThenMultiply() {
        RuntimeValue result = interpreter.visit(mul(add(intLit(2), intLit(3)), intLit(4)));

        assertEquals(20, result.asInt());
    }

    @Test
    public void multiPartExprSubtractProduct() {
        RuntimeValue result = interpreter.visit(sub(intLit(10), mul(intLit(2), intLit(3))));

        assertEquals(4, result.asInt());
    }

    @Test
    public void multiPartExprThreeOperators() {
        AdditiveExpressionNode expr = add(div(intLit(10), intLit(2)),
                sub(mul(intLit(3), intLit(4)), intLit(1)));

        assertEquals(16, interpreter.visit(expr).asInt());
    }

    @Test
    public void multiPartExprFloatArithmetic() {
        MultiplicativeExpressionNode expr = mul(
                add(floatLit(1.5f), floatLit(2.5f)),
                div(floatLit(4.0f), floatLit(2.0f)));

        assertEquals(8.0f, interpreter.visit(expr).asFloat(), 0.0001f);
    }

    @Test
    public void multiPartExprUnaryNegationOfSum() {
        UnaryExpressionNode expr = new UnaryExpressionNode(position, add(intLit(3), intLit(2)));

        assertEquals(-5, interpreter.visit(expr).asInt());
    }

    @Test
    public void multiPartExprDoubleUnaryNegation() {
        UnaryExpressionNode expr = new UnaryExpressionNode(position,
                new UnaryExpressionNode(position, intLit(5)));

        assertEquals(5, interpreter.visit(expr).asInt());
    }

    @Test
    public void logicalExprChainedAndAllTrue() {
        LogicalExpressionNode expr = and(and(gt(intLit(3), intLit(1)),
                        lt(intLit(5), intLit(10))),
                eq(intLit(2), intLit(2)));

        assertTrue(interpreter.visit(expr).asBool());
    }

    @Test
    public void logicalExprOrWithFalseLeft() {
        LogicalExpressionNode expr = or(gt(intLit(1), intLit(5)), eq(intLit(3), intLit(3)));

        assertTrue(interpreter.visit(expr).asBool());
    }

    @Test
    public void logicalExprNegatedBoolInAnd() {
        ExpressionNode notTrue  = new UnaryExpressionNode(position, boolLit(true));
        ExpressionNode notFalse = new UnaryExpressionNode(position, boolLit(false));

        assertFalse(interpreter.visit(and(notTrue, notFalse)).asBool());
    }

    @Test
    public void logicalExprAndShortCircuitSkipsRight() {
        ExpressionNode dangerous = div(intLit(1), intLit(0));
        LogicalExpressionNode expr = and(boolLit(false), dangerous);

        assertDoesNotThrow(() -> interpreter.visit(expr));
    }

    @Test
    public void logicalExprOrShortCircuitSkipsRight() {
        ExpressionNode dangerous = div(intLit(1), intLit(0));
        LogicalExpressionNode expr = or(boolLit(true), dangerous);

        assertDoesNotThrow(() -> interpreter.visit(expr));
    }

    @Test
    public void stringConcatThreePartsChain() {
        AdditiveExpressionNode expr = add(add(add(strLit("Hello"), strLit(", ")),
                strLit("World")), strLit("!"));

        assertEquals("Hello, World!", interpreter.visit(expr).asString().toString());
    }

    @Test
    public void stringConcatEmptyStrings() {
        assertEquals("", interpreter.visit(add(strLit(""), strLit(""))).asString().toString());
    }

    @Test
    public void funcidDynamicDispatch() {
        ParameterNode paramX = new ParameterNode(position, intType(), id("x"));
        FunctionDefinitionNode doubleFn = new FunctionDefinitionNode(
                position, intType(), id("doubleIt"), List.of(paramX),
                new BlockNode(position, List.of(new ReturnStatementNode(position, mul(id("x"),
                        intLit(2))))));

        FunctionDefinitionNode dummyMain = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), new BlockNode(position, List.of()));
        interpreter.interpret(new ProgramNode(List.of(doubleFn, dummyMain)), "test");

        FunctionCallNode callViaFuncid = new FunctionCallNode(position, funcidLit("doubleIt"),
                List.of(intLit(6)));

        assertEquals(12, interpreter.visit(callViaFuncid).asInt());
    }

    @Test
    public void funcidInvalidWrongArgCountViaFuncid() {
        ParameterNode paramX = new ParameterNode(position, intType(), id("x"));
        FunctionDefinitionNode doubleFn = new FunctionDefinitionNode(
                position, intType(), id("doubleIt"), List.of(paramX),
                new BlockNode(position, List.of(new ReturnStatementNode(position, mul(id("x"), intLit(2))))));

        FunctionDefinitionNode dummyMain = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), new BlockNode(position, List.of()));
        interpreter.interpret(new ProgramNode(List.of(doubleFn, dummyMain)), "test");

        FunctionCallNode badCall = new FunctionCallNode(position, funcidLit("doubleIt"), List.of());

        assertThrows(InvalidFunctionCallArgumentNumberError.class,
                () -> interpreter.visit(badCall));
    }

    @Test
    public void listIndexReadMiddleElement() {
        ListNode list = new ListNode(position, List.of(intLit(10), intLit(20), intLit(30)));
        IndexCallNode indexNode = new IndexCallNode(position, list, intLit(1));

        assertEquals(20, interpreter.visit(indexNode).asInt());
    }

    @Test
    public void listInvalidIndexOutOfBounds() {
        ListNode list = new ListNode(position, List.of(intLit(1), intLit(2)));
        IndexCallNode indexNode = new IndexCallNode(position, list, intLit(5));

        assertThrows(RuntimeException.class, () -> interpreter.visit(indexNode));
    }

    @Test
    public void listSizeMethodReturnsCount() {
        ListNode list = new ListNode(position, List.of(intLit(1), intLit(2), intLit(3), intLit(4)));
        MethodCallNode sizeCall = new MethodCallNode(position, list, id("size"), List.of());

        assertEquals(4, interpreter.visit(sizeCall).asInt());
    }

    @Test
    public void tupleIndexReadFirstElement() {
        TupleNode tuple = new TupleNode(position, List.of(strLit("Alice"), intLit(95)));
        IndexCallNode idx = new IndexCallNode(position, tuple, intLit(0));

        assertEquals("Alice", interpreter.visit(idx).asString().toString());
    }

    @Test
    public void tupleInvalidIndexOutOfBounds() {
        TupleNode tuple = new TupleNode(position, List.of(strLit("Alice"), intLit(95)));
        IndexCallNode idx = new IndexCallNode(position, tuple, intLit(2));

        assertThrows(RuntimeException.class, () -> interpreter.visit(idx));
    }

    @Test
    public void dictKeyLookupReturnsValue() {
        DictNode dict = new DictNode(position,
                List.of(strLit("a"), strLit("b")),
                List.of(intLit(1), intLit(2)));
        IndexCallNode idx = new IndexCallNode(position, dict, strLit("b"));

        assertEquals(2, interpreter.visit(idx).asInt());
    }

    @Test
    public void dictInvalidMissingKey() {
        DictNode dict = new DictNode(position,
                List.of(strLit("a")),
                List.of(intLit(1)));
        IndexCallNode idx = new IndexCallNode(position, dict, strLit("z"));

        assertThrows(RuntimeException.class, () -> interpreter.visit(idx));
    }

    @Test
    public void dictHasKeyTrueForExistingKey() {
        DictNode dict = new DictNode(position,
                List.of(strLit("x")),
                List.of(intLit(42)));
        MethodCallNode hasKey = new MethodCallNode(position, dict, id("hasKey"),
                List.of(strLit("x")));

        assertTrue(interpreter.visit(hasKey).asBool());
    }

    @Test
    public void dictHasKeyFalseForMissingKey() {
        DictNode dict = new DictNode(position,
                List.of(strLit("x")),
                List.of(intLit(42)));
        MethodCallNode hasKey = new MethodCallNode(position, dict, id("hasKey"),
                List.of(strLit("y")));

        assertFalse(interpreter.visit(hasKey).asBool());
    }

    @Test
    public void dictSizeMethodReturnsCount() {
        DictNode dict = new DictNode(position,
                List.of(strLit("a"), strLit("b"), strLit("c")),
                List.of(intLit(1), intLit(2), intLit(3)));
        MethodCallNode size = new MethodCallNode(position, dict, id("size"), List.of());

        assertEquals(3, interpreter.visit(size).asInt());
    }

    @Test
    public void dictEmptyDictSizeIsZero() {
        DictNode dict = new DictNode(position, List.of(), List.of());
        MethodCallNode size = new MethodCallNode(position, dict, id("size"), List.of());

        assertEquals(0, interpreter.visit(size).asInt());
    }


    @Test
    public void dictInvalidDuplicateKeyThrows() {
        DictNode dict = new DictNode(position,
                List.of(strLit("dup"), strLit("dup")),
                List.of(intLit(1), intLit(2)));

        assertThrows(RuntimeException.class, () -> interpreter.visit(dict));
    }

    @Test
    public void stringIndexReadCharacter() {
        IndexCallNode idx = new IndexCallNode(position, strLit("hello"), intLit(1));

        assertEquals('e', interpreter.visit(idx).asChar());
    }

    @Test
    public void stringInvalidIndexOutOfBounds() {
        IndexCallNode idx = new IndexCallNode(position, strLit("hi"), intLit(5));

        assertThrows(RuntimeException.class, () -> interpreter.visit(idx));
    }

    @Test
    public void forEachIteratesString() {
        ForEachStatementNode forEach = new ForEachStatementNode(position,
                charType(), id("ch"), strLit("abc"),
                new BlockNode(position, List.of()));

        assertDoesNotThrow(() -> runInMain(forEach));
    }

    @Test
    public void forEachIteratesTuple() {
        TupleNode tuple = new TupleNode(position, List.of(intLit(1), intLit(2), intLit(3)));
        BlockNode body = new BlockNode(position, List.of(
                declare(new TupleTypeNode(position, List.of(intType(), intType(), intType())), "t", tuple),
                new ForEachStatementNode(position, intType(), id("elem"), id("t"),
                        new BlockNode(position, List.of()))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(position, voidType(), id("main"), List.of(), body);

        assertDoesNotThrow(() -> interpreter.interpret(new ProgramNode(List.of(main)), "test"));
    }

    @Test
    public void forEachIteratesDictItems() {
        DictNode dict = new DictNode(position,
                List.of(strLit("a"), strLit("b"), strLit("c")),
                List.of(intLit(1), intLit(2), intLit(3)));

        TupleTypeNode pairType = new TupleTypeNode(position, List.of(stringType(), intType()));
        MethodCallNode items = new MethodCallNode(position, id("d"), id("items"), List.of());

        BlockNode body = new BlockNode(position, List.of(
                declare(new DictTypeNode(position, stringType(), intType()), "d", dict),
                new ForEachStatementNode(position, pairType, id("pair"), items,
                        new BlockNode(position, List.of()))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(position, voidType(), id("main"),
                List.of(), body);

        assertDoesNotThrow(() -> interpreter.interpret(new ProgramNode(List.of(main)), "test"));
    }

    @Test
    public void linqWhereOrderByDescSelect() {
        DictNode grades = new DictNode(position,
                List.of(strLit("Tim"), strLit("Bob"), strLit("Sue"), strLit("Zoe")),
                List.of(intLit(1), intLit(5), intLit(3), intLit(2)));

        RelationalExpressionNode where = gt(id("value"), intLit(2));
        OrderByNode orderBy = new OrderByNode(position, id("value"), false);
        ExpressionListNode select = new ExpressionListNode(position, List.of(id("key"), id("value")));

        LinqQueryNode query = new LinqQueryNode(position,
                id("key"), id("value"), grades, where, orderBy, false, null, select);

        RuntimeValue result = interpreter.visit(query);
        assertInstanceOf(LsList.class, result);

        LsList list = (LsList) result;
        assertEquals(2, list.size());

        LsTuple first = (LsTuple) list.get(new LsInt(0));
        assertEquals(5, first.get(new LsInt(1)).asInt());

        LsTuple second = (LsTuple) list.get(new LsInt(1));
        assertEquals(3, second.get(new LsInt(1)).asInt());
    }

    @Test
    public void linqWhereAndOrderByAscTake() {
        DictNode grades = new DictNode(position,
                List.of(strLit("Tim"), strLit("Bob"), strLit("Sue"), strLit("Zoe")),
                List.of(intLit(1), intLit(5), intLit(4), intLit(2)));

        ExpressionNode where = and(gt(id("value"), intLit(1)), lt(id("value"), intLit(5)));
        OrderByNode orderBy = new OrderByNode(position, id("value"), true);
        ExpressionListNode select = new ExpressionListNode(position, List.of(id("key"), id("value")));

        LinqQueryNode query = new LinqQueryNode(position,
                id("key"), id("value"), grades, where, orderBy, true, intLit(2), select);

        RuntimeValue result = interpreter.visit(query);
        assertInstanceOf(LsList.class, result);
        assertEquals(2, ((LsList) result).size());

        LsTuple first = (LsTuple)((LsList) result).get(new LsInt(0));

        assertEquals(2, first.get(new LsInt(1)).asInt());
    }

    @Test
    public void linqTakeOneLimitsResult() {
        DictNode grades = new DictNode(position,
                List.of(strLit("Alice"), strLit("Bob"), strLit("Carol")),
                List.of(intLit(3), intLit(1), intLit(2)));

        OrderByNode orderBy = new OrderByNode(position, id("value"), false);
        ExpressionListNode select = new ExpressionListNode(position, List.of(id("key"), id("value")));

        LinqQueryNode query = new LinqQueryNode(position,
                id("key"), id("value"), grades, null, orderBy, false, intLit(1), select);

        RuntimeValue result = interpreter.visit(query);
        assertEquals(1, ((LsList) result).size());
    }

    @Test
    public void linqAggregateCountNoFilter() {
        DictNode grades = new DictNode(position,
                List.of(strLit("a"), strLit("b"), strLit("c"), strLit("d")),
                List.of(intLit(1), intLit(2), intLit(3), intLit(4)));

        AggregateFunctionNode count = new AggregateFunctionNode(position, TokenType.T_COUNT, id("value"));
        LinqQueryNode query = new LinqQueryNode(position,
                id("key"), id("value"), grades, null, null, true,
                null, count);

        assertEquals(4, interpreter.visit(query).asInt());
    }

    @Test
    public void linqAggregateSumWithFilter() {
        DictNode grades = new DictNode(position,
                List.of(strLit("a"), strLit("b"), strLit("c"), strLit("d")),
                List.of(intLit(1), intLit(2), intLit(3), intLit(4)));

        RelationalExpressionNode where = new RelationalExpressionNode(
                position, id("value"), intLit(2), RelationalOperator.GREATER_EQUAL);
        AggregateFunctionNode sum = new AggregateFunctionNode(position, TokenType.T_SUM, id("value"));
        LinqQueryNode query = new LinqQueryNode(position,
                id("key"), id("value"), grades, where, null, true, null, sum);

        assertEquals(9, interpreter.visit(query).asInt());
    }

    @Test
    public void linqAggregateMaxWithFilter() {
        DictNode dict = new DictNode(position,
                List.of(strLit("a"), strLit("b"), strLit("c")),
                List.of(intLit(1), intLit(5), intLit(3)));

        RelationalExpressionNode where = lt(id("value"), intLit(5));
        AggregateFunctionNode max = new AggregateFunctionNode(position, TokenType.T_MAX, id("value"));
        LinqQueryNode query = new LinqQueryNode(position,
                id("key"), id("value"), dict, where, null, true, null, max);

        assertEquals(3, interpreter.visit(query).asInt());
    }

    @Test
    public void linqAaggregateMinReturnsSmallest() {
        DictNode dict = new DictNode(position,
                List.of(strLit("a"), strLit("b"), strLit("c")),
                List.of(intLit(7), intLit(2), intLit(5)));

        AggregateFunctionNode min = new AggregateFunctionNode(position, TokenType.T_MIN, id("value"));
        LinqQueryNode query = new LinqQueryNode(position,
                id("key"), id("value"), dict, null, null, true, null, min);

        assertEquals(2, interpreter.visit(query).asInt());
    }

    @Test
    public void linqInvalidWhereUndeclaredVariableThrows() {
        DictNode dict = new DictNode(position,
                List.of(strLit("a")), List.of(intLit(1)));

        ExpressionNode where = gt(id("number"), intLit(0));
        ExpressionListNode select = new ExpressionListNode(position, List.of(id("key")));
        LinqQueryNode query = new LinqQueryNode(position,
                id("key"), id("value"), dict, where, null, true, null, select);

        assertThrows(UndeclaredVariableError.class, () -> interpreter.visit(query));
    }

    @Test
    public void linqInvalidSumOnStringColumnThrows() {
        DictNode dict = new DictNode(position,
                List.of(strLit("a"), strLit("b")),
                List.of(strLit("x"), strLit("y")));

        AggregateFunctionNode sum = new AggregateFunctionNode(position, TokenType.T_SUM, id("value"));
        LinqQueryNode query = new LinqQueryNode(position,
                id("key"), id("value"), dict, null, null, true, null, sum);

        assertThrows(LinqTypeError.class, () -> interpreter.visit(query));
    }

    @Test
    public void linqInvalidNonDictSourceThrows() {
        ListNode list = new ListNode(position, List.of(intLit(1)));
        ExpressionListNode select = new ExpressionListNode(position, List.of(id("key")));
        LinqQueryNode query = new LinqQueryNode(position,
                id("key"), null, list, null, null, true, null,
                select);

        assertThrows(LinqTypeError.class, () -> interpreter.visit(query));
    }

    @Test
    public void dictSortWithCustomComparator() {
        TupleTypeNode pairType = new TupleTypeNode(position, List.of(stringType(), intType()));
        ParameterNode p1 = new ParameterNode(position, pairType, id("p1"));
        ParameterNode p2 = new ParameterNode(position, pairType, id("p2"));

        ExpressionNode p1val = new IndexCallNode(position, id("p1"), intLit(1));
        ExpressionNode p2val = new IndexCallNode(position, id("p2"), intLit(1));
        ReturnStatementNode ret = new ReturnStatementNode(position, gt(p1val, p2val));

        FunctionDefinitionNode comparator = new FunctionDefinitionNode(
                position, boolType(), id("descByValue"), List.of(p1, p2),
                new BlockNode(position, List.of(ret)));

        FunctionDefinitionNode dummyMain = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), new BlockNode(position, List.of()));
        interpreter.interpret(new ProgramNode(List.of(comparator, dummyMain)), "test");

        DictNode dict = new DictNode(position,
                List.of(strLit("Bob"), strLit("Tim"), strLit("Mia"), strLit("Sue")),
                List.of(intLit(1), intLit(4), intLit(3), intLit(2)));

        MethodCallNode sortCall = new MethodCallNode(position, dict, id("sort"),
                List.of(funcidLit("descByValue")));
        RuntimeValue result = interpreter.visit(sortCall);

        assertInstanceOf(LsList.class, result);
        LsList sorted = (LsList) result;

        LsTuple first = (LsTuple) sorted.get(new LsInt(0));

        assertEquals(4, first.get(new LsInt(1)).asInt());
        assertEquals("Tim", first.get(new LsInt(0)).asString().toString());
    }

    @Test
    public void conversionIntToFloatToString() {
        FunctionCallNode toFloat = new FunctionCallNode(position, id("toFloat"), List.of(intLit(3)));
        FunctionCallNode toString = new FunctionCallNode(position, id("toString"), List.of(toFloat));
        RuntimeValue result = interpreter.visit(toString);

        assertEquals("3.0", result.asString().toString());
    }

    @Test
    public void conversionCharToInt() {
        FunctionCallNode call = new FunctionCallNode(position, id("toInt"), List.of(charLit('7')));

        assertEquals(7, interpreter.visit(call).asInt());
    }

    @Test
    public void conversionStringToInt() {
        FunctionCallNode call = new FunctionCallNode(position, id("toInt"), List.of(strLit("42")));

        assertEquals(42, interpreter.visit(call).asInt());
    }

    @Test
    public void conversionIntToChar() {
        FunctionCallNode call = new FunctionCallNode(position, id("toChar"), List.of(intLit(5)));

        assertEquals('5', interpreter.visit(call).asChar());
    }

    @Test
    public void conversionSingleCharStringToChar() {
        FunctionCallNode call = new FunctionCallNode(position, id("toChar"), List.of(strLit("z")));

        assertEquals('z', interpreter.visit(call).asChar());
    }

    @Test
    public void conversionStringToFloat() {
        FunctionCallNode call = new FunctionCallNode(position, id("toFloat"), List.of(strLit("3.14")));

        assertEquals(3.14f, interpreter.visit(call).asFloat(), 0.001f);
    }

    @Test
    public void conversionInvalidStringCommaToFloatThrows() {
        FunctionCallNode call = new FunctionCallNode(position, id("toFloat"), List.of(strLit("3,14")));
        assertThrows(TypeMismatchError.class, () -> interpreter.visit(call));
    }

    @Test
    public void ifElifSecondElifBranchSelected() {
        BlockNode body = new BlockNode(position, List.of(
                declare(intType(), "x", intLit(3)),
                new IfStatementNode(position,
                        eq(id("x"), intLit(1)),
                        new BlockNode(position, List.of(declare(intType(), "r", intLit(100)))),
                        List.of(eq(id("x"), intLit(2)), eq(id("x"), intLit(3))),
                        List.of(
                                new BlockNode(position, List.of(declare(intType(), "r", intLit(200)))),
                                new BlockNode(position, List.of(declare(intType(), "r", intLit(300))))
                        ),
                        new BlockNode(position, List.of(declare(intType(), "r", intLit(999)))))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(position, voidType(), id("main"), List.of(), body);
        assertDoesNotThrow(() -> interpreter.interpret(new ProgramNode(List.of(main)), "test"));
    }

    @Test
    public void ifElifInvalidNonBoolElifConditionThrows() {
        IfStatementNode ifNode = new IfStatementNode(position,
                boolLit(false),
                new BlockNode(position, List.of()),
                List.of(intLit(1)),
                List.of(new BlockNode(position, List.of())),
                new BlockNode(position, List.of()));

        assertThrows(TypeMismatchError.class, () -> runInMain(ifNode));
    }

    @Test
    public void integration_chainedReassignments() {
        BlockNode body = new BlockNode(position, List.of(
                declare(intType(), "x", intLit(10)),
                new AssignmentNode(position, id("x"), add(id("x"), intLit(5))),
                new AssignmentNode(position, id("x"), mul(id("x"), intLit(2)))
        ));
        FunctionDefinitionNode main = new FunctionDefinitionNode(position, voidType(), id("main"), List.of(), body);
        assertDoesNotThrow(() -> interpreter.interpret(new ProgramNode(List.of(main)), "test"));
    }

    @Test
    public void integration_complexExpressionAsArgument() {
        ParameterNode paramX = new ParameterNode(position, intType(), id("x"));
        FunctionDefinitionNode doubleFn = new FunctionDefinitionNode(
                position, intType(), id("doubleIt"), List.of(paramX),
                new BlockNode(position, List.of(new ReturnStatementNode(position, mul(id("x"), intLit(2))))));

        FunctionDefinitionNode dummyMain = new FunctionDefinitionNode(
                position, voidType(), id("main"), List.of(), new BlockNode(position, List.of()));
        interpreter.interpret(new ProgramNode(List.of(doubleFn, dummyMain)), "test");

        ExpressionNode arg = mul(add(intLit(3), intLit(4)), intLit(2));
        FunctionCallNode call = new FunctionCallNode(position, id("doubleIt"), List.of(arg));

        assertEquals(28, interpreter.visit(call).asInt());
    }
}
