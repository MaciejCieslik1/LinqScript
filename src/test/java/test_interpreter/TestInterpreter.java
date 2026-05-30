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

    private void runInMain(StatementNode statement) {
        BlockNode body = new BlockNode(position, List.of(statement));
        FunctionDefinitionNode main = new FunctionDefinitionNode(position, new PrimaryTypeNode(position, "void"),
                new IdentifierNode(position, "main"), List.of(), body);
        ProgramNode program = new ProgramNode(List.of(main));

        interpreter.interpret(program, "test");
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
}