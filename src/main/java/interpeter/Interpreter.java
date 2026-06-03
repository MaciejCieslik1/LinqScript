package interpeter;

import interpeter.exceptions.*;
import interpeter.exceptions.symbol_table_exceptions.InvalidConversionError;
import interpeter.exceptions.symbol_table_exceptions.UndeclaredFunctionError;
import interpeter.exceptions.symbol_table_exceptions.UndeclaredVariableError;
import interpeter.interfaces.Indexable;
import interpeter.interfaces.LsIterable;
import interpeter.interfaces.Visitor;
import interpeter.values.*;
import lexer.TokenType;
import lombok.Getter;
import parser.nodes.*;
import parser.nodes.expression_nodes.*;
import parser.nodes.expression_nodes.operators.AdditiveOperator;
import parser.nodes.expression_nodes.operators.LogicalOperator;
import parser.nodes.expression_nodes.operators.MultiplicativeOperator;
import parser.nodes.expression_nodes.operators.RelationalOperator;
import parser.nodes.literal_nodes.*;
import parser.nodes.literal_nodes.complex.DictNode;
import parser.nodes.literal_nodes.complex.ListNode;
import parser.nodes.literal_nodes.complex.TupleNode;
import parser.nodes.statements_nodes.*;
import parser.nodes.type_nodes.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

@Getter
public class Interpreter implements Visitor<RuntimeValue> {
    private final SymbolTable symbolTable = new SymbolTable();
    private String filename;
    private boolean isReturning = false;
    private RuntimeValue returnValue = null;
    private int callDepth = 0;
    private static final int MAX_CALL_DEPTH = 100;
    private boolean isException = true;

    public void interpret(ProgramNode program, String filename) {
        isException = false;
        this.filename = filename;
        try {
            program.accept(this);
            isException = false;
        }
        catch (LinqScriptError error) {
            System.err.println(error.getMessage());
            isException = true;
        }
        catch (StackOverflowError error) {
            System.err.println("Runtime error: Stack overflow, infinite recursion");
            isException = true;
        }
        catch (RuntimeException error) {
            System.err.println("Unexpected runtime error: " + error.getMessage());
            isException = true;
        }
    }

    @Override
    public RuntimeValue visit(IntLitNode node) {
        return new LsInt(node.getValue());
    }

    @Override
    public RuntimeValue visit(FloatLitNode node) {
        return new LsFloat(node.getValue());
    }

    @Override
    public RuntimeValue visit(BoolLitNode node) {
        return new LsBool(node.getValue());
    }

    @Override
    public RuntimeValue visit(CharLitNode node) {
        return new LsChar(node.getValue());
    }

    @Override
    public RuntimeValue visit(StringLitNode node) {
        return new LsString(node.getValue());
    }

    @Override
    public RuntimeValue visit(FuncidLitNode node) {
        return new LsFuncid(node.getValue());
    }

    @Override
    public RuntimeValue visit(ProgramNode node) {
        try {
            for (FunctionDefinitionNode function : node.getFunctions()) {
                symbolTable.declareFunction(function.getName().getName(), function);
            }
            FunctionDefinitionNode main = symbolTable.getFunction("main");
            return main.accept(this);
        }
        catch (RuntimeError error) {
            throw error;
        }
        catch (LinqScriptError error) {
            throw new RuntimeSymbolTableError(filename, node.getPosition(), error.getMessage());
        }
    }

    @Override
    public RuntimeValue visit(BlockNode node) {
        symbolTable.pushScope();
        for (StatementNode statement : node.getStatements()) {
            statement.accept(this);

            if (isReturning) {
                break;
            }
        }
        symbolTable.popScope();
        return null;
    }

    @Override
    public RuntimeValue visit(VariableDeclarationNode node) {
        RuntimeValue value = node.getInitializer().accept(this);
        String expectedType = node.getType().accept(this).getTypeName();

        if (!expectedType.equals(value.getTypeName()) &&
                !(expectedType.equals("funcid") && value.getTypeName().equals("String"))) {
            throw new TypeMismatchError(filename, node.getPosition(),
                    "Type mismatch: Cannot assign " + value.getTypeName() +
                            " to a variable of type " + expectedType);
        }

        try {
            symbolTable.declareVariable(node.getIdentifier().getName(), value);
        }
        catch (LinqScriptError error) {
            throw new RuntimeSymbolTableError(filename, node.getPosition(), error.getMessage()) {};
        }

        return null;
    }

    @Override
    public RuntimeValue visit(IdentifierNode node) {
        try {
            return symbolTable.getVariable(node.getName());
        }
        catch (UndeclaredVariableError error) {
            throw new RuntimeSymbolTableError(filename, node.getPosition(), error.getMessage());
        }
    }

    @Override
    public RuntimeValue visit(AssignmentNode node) {
        RuntimeValue value = node.getRightNode().accept(this);
        Node left = node.getLeftNode();

        if (left instanceof IdentifierNode identifier) {
            try {
                symbolTable.reassignVariable(identifier.getName(), value);
            }
            catch (LinqScriptError error) {
                throw new RuntimeSymbolTableError(filename, node.getPosition(), error.getMessage());
            }
        }
        else if (left instanceof IndexCallNode indexCall) {
            RuntimeValue object = indexCall.getObject().accept(this);
            RuntimeValue index = indexCall.getIndex().accept(this);

            try {
                if (object instanceof LsList list) list.set(index.asInt(), value);
                else if (object instanceof LsTuple tuple) tuple.set(index.asInt(), value);
                else if (object instanceof LsDict dict) dict.set(index, value);
                else if (object instanceof LsString string) string.set(index.asInt(), value.asChar());
                else throw new InvalidObjectToIndexError(filename, indexCall.getPosition(),
                            "Cannot perform index operation on this object");
            }
            catch (InvalidObjectToIndexError error) {
                throw error;
            }
            catch (LinqScriptError error) {
                throw new RuntimeValueError(filename, indexCall.getPosition(), error.getMessage());
            }
        }
        return null;
    }
    @Override
    public RuntimeValue visit(ReturnStatementNode node) {
        if (node.getExpression() != null) {
            returnValue = node.getExpression().accept(this);
        }
        else {
            returnValue = null;
        }

        isReturning = true;
        return null;
    }

    @Override
    public RuntimeValue visit(FunctionDefinitionNode node) {
        node.getBody().accept(this);
        RuntimeValue result = returnValue;
        String declaredReturnType = node.getReturnType().accept(this).getTypeName();

        if (!declaredReturnType.equals("void")) {
            if (result == null) {
                throw new TypeMismatchError(filename, node.getPosition(),
                        "Function '" + node.getName().getName() + "' declares return type '" +
                                declaredReturnType + "' but no value was returned");
            }
            if (!result.getTypeName().equals(declaredReturnType)) {
                throw new TypeMismatchError(filename, node.getPosition(),
                        "Function '" + node.getName().getName() + "' declares return type '" +
                                declaredReturnType + "' but returned '" + result.getTypeName() + "'");
            }
        }


        returnValue = null;
        isReturning = false;

        return result;
    }

    @Override
    public RuntimeValue visit(FunctionCallNode node) throws InvalidFunctionCallError, InvalidFunctionCallArgumentNumberError {
        if (callDepth >= MAX_CALL_DEPTH) {
            throw new RuntimeError(filename, node.getPosition(),
            "Stack overflow: maximum call depth of " + MAX_CALL_DEPTH + " exceeded") {};
        }
        callDepth++;

        try {
            String functionName;

            if (node.getTarget() instanceof IdentifierNode identifier) {
                functionName = identifier.getName();
            }
            else {
                RuntimeValue target = node.getTarget().accept(this);
                if (target instanceof LsFuncid funcid) {
                    functionName = funcid.getValue();
                }
                else {
                    throw new InvalidFunctionCallError(filename, node.getPosition(),
                            "Invalid element as function call");
                }
            }
            FunctionDefinitionNode function;
            try {
                function = symbolTable.getFunction(functionName);
            } catch (UndeclaredFunctionError error) {
                throw new RuntimeSymbolTableError(filename, node.getPosition(), error.getMessage());
            }

            if (function instanceof BuiltInFunctionNode builtIn) {
                List<RuntimeValue> evaluatedArguments = new ArrayList<>();
                for (ExpressionNode argument : node.getArguments()) {
                    evaluatedArguments.add(argument.accept(this));
                }

                return executeBuiltIn(builtIn, evaluatedArguments, node);
            }

            List<ParameterNode> parameters = function.getParameters();
            List<ExpressionNode> arguments = node.getArguments();

            if (parameters.size() != arguments.size()) {
                throw new InvalidFunctionCallArgumentNumberError(filename, node.getPosition(),
                        "Expected " + parameters.size() + " arguments in function call but got " +
                                arguments.size());
            }

            List<RuntimeValue> evaluatedArguments = new ArrayList<>();
            for (ExpressionNode argument : arguments) {
                evaluatedArguments.add(argument.accept(this));
            }

            symbolTable.pushScope();
            for (int i = 0; i < parameters.size(); i++) {
                ParameterNode parameter = parameters.get(i);
                RuntimeValue argumentValue = evaluatedArguments.get(i);

                String expectedType = parameter.getType().toString();
                String actualType = argumentValue.getTypeName();

                if (!expectedType.equals(actualType)) {
                    symbolTable.popScope();

                    throw new InvalidFunctionCallError(filename, node.getPosition(),
                            "Type mismatch for parameter '" + parameter.getName().getName() +
                                    "'. Expected " + expectedType + " but got " + actualType);
                }

                symbolTable.declareVariable(parameters.get(i).getName().getName(), evaluatedArguments.get(i));
            }
            RuntimeValue result = function.accept(this);

            symbolTable.popScope();

            returnValue = null;
            isReturning = false;
            return result;
        }
        finally {
            callDepth--;
        }
    }

    private RuntimeValue executeBuiltIn(BuiltInFunctionNode builtIn,
                                        List<RuntimeValue> evaluatedArguments, FunctionCallNode node) {
        try {
            return builtIn.execute(evaluatedArguments);
        } catch (InvalidConversionError error) {
            throw new TypeMismatchError(filename, node.getPosition(), error.getMessage());
        }
    }

    @Override
    public RuntimeValue visit(ParameterNode node) {
        return null;
    }

    @Override
    public RuntimeValue visit(AdditiveExpressionNode node) throws TypeMismatchError {
        RuntimeValue left = node.getLeftOperand().accept(this);
        RuntimeValue right = node.getRightOperand().accept(this);

        if (node.getOperator() == AdditiveOperator.PLUS) {
            if (left.isInt() && right.isInt()) {
                return new LsInt(left.asInt() + right.asInt());
            }
            else if (left.isFloat() && right.isFloat()) {
                return new LsFloat(left.asFloat() + right.asFloat());
            }
            else if (left.isString() && right.isString()) {
                LsString lsLeftString = left.asString();
                LsString lsRightString = right.asString();
                return lsLeftString.concat(lsRightString);
            }
            else {
                throw new TypeMismatchError(filename, node.getPosition(),
                    "Invalid types. Cannot apply '+' to " + left.getTypeName() + " and '" +
                        right.getTypeName());
            }
        }
        else {
            if (left.isInt() && right.isInt()) {
                return new LsInt(left.asInt() - right.asInt());
            }
            else if (left.isFloat() && right.isFloat()) {
                return new LsFloat(left.asFloat() - right.asFloat());
            }
            else {
                throw new TypeMismatchError(filename, node.getPosition(),
                        "Invalid types. Cannot apply '-' to " + left.getTypeName() + " and " +
                                right.getTypeName());
            }
        }
    }

    @Override
    public RuntimeValue visit(MultiplicativeExpressionNode node) throws TypeMismatchError, DivisionByZeroError {
        RuntimeValue left = node.getLeftOperand().accept(this);
        RuntimeValue right = node.getRightOperand().accept(this);

        if (node.getOperator() == MultiplicativeOperator.MULTIPLICATION) {
            if (left.isInt() && right.isInt()) {
                return new LsInt(left.asInt() * right.asInt());
            }
            else if (left.isFloat() && right.isFloat()) {
                return new LsFloat(left.asFloat() * right.asFloat());
            }
            else {
                throw new TypeMismatchError(filename, node.getPosition(),
                    "Invalid types. Cannot apply '*' to " + left.getTypeName() + " and " +
                        right.getTypeName());
            }
        }
        else {
            if (right.isInt() && right.asInt() == 0) {
                throw new DivisionByZeroError(filename, node.getPosition(), "Division by zero");
            }
            if (right.isFloat() && right.asFloat() == 0.0f) {
                throw new DivisionByZeroError(filename, node.getPosition(), "Division by zero");
            }
            if (left.isInt() && right.isInt()) {
                return new LsInt(left.asInt() / right.asInt());
            }
            else if (left.isFloat() && right.isFloat()) {
                return new LsFloat(left.asFloat() / right.asFloat());
            }
            else {
                throw new TypeMismatchError(filename, node.getPosition(),
                    "Invalid types. Cannot apply '/' to " + left.getTypeName() + " and " +
                        right.getTypeName());
            }
        }
    }

    @Override
    public RuntimeValue visit(UnaryExpressionNode node) throws TypeMismatchError {
        RuntimeValue operand = node.getOperand().accept(this);

        if (operand.isInt()) {
            return new LsInt(-operand.asInt());
        }
        else if (operand.isFloat()) {
            return new LsFloat(-operand.asFloat());
        }
        else if (operand.isBool()) {
            return new LsBool(!operand.asBool());
        }
        else {
            throw new TypeMismatchError(filename, node.getPosition(),
                "Invalid type:. Cannot negate " + operand.getTypeName());
        }
    }

    @Override
    public RuntimeValue visit(RelationalExpressionNode node) throws TypeMismatchError {
        RuntimeValue left = node.getLeftOperand().accept(this);
        RuntimeValue right = node.getRightOperand().accept(this);

        if (node.getOperator() == RelationalOperator.EQUAL) {
            return new LsBool(left.equals(right));
        }
        if (node.getOperator() == RelationalOperator.NOT_EQUAL) {
            return new LsBool(!left.equals(right));
        }

        if (node.getOperator() == RelationalOperator.LESS) {
            if (left.isInt() && right.isInt()) {
                return new LsBool(left.asInt() < right.asInt());
            }
            else if (left.isFloat() && right.isFloat()) {
                return new LsBool(left.asFloat() < right.asFloat());
            }
            else {
                throw new TypeMismatchError(filename, node.getPosition(),
                        "Invalid types. Cannot apply '<' to " + left.getTypeName() + " and " +
                                right.getTypeName());
            }
        }
        if (node.getOperator() == RelationalOperator.GREATER) {
            if (left.isInt() && right.isInt()) {
                return new LsBool(left.asInt() > right.asInt());
            }
            else if (left.isFloat() && right.isFloat()) {
                return new LsBool(left.asFloat() > right.asFloat());
            }
            else
                throw new TypeMismatchError(filename, node.getPosition(),
                    "Invalid types. Cannot apply '>' to " + left.getTypeName() + " and " +
                            right.getTypeName());
        }
        if (node.getOperator() == RelationalOperator.LESS_EQUAL) {
            if (left.isInt() && right.isInt()) {
                return new LsBool(left.asInt() <= right.asInt());
            }
            else if (left.isFloat() && right.isFloat()) {
                return new LsBool(left.asFloat() <= right.asFloat());
            }
            else {
                throw new TypeMismatchError(filename, node.getPosition(),
                        "Invalid types. Cannot apply '<=' to " + left.getTypeName() + " and " +
                                right.getTypeName());
            }
        }
        else {
            if (left.isInt() && right.isInt()) {
                return new LsBool(left.asInt() >= right.asInt());
            }
            else if (left.isFloat() && right.isFloat()) {
                return new LsBool(left.asFloat() >= right.asFloat());
            }
            else {
                throw new TypeMismatchError(filename, node.getPosition(),
                        "Invalid types. Cannot apply '>=' to " + left.getTypeName() + " and " +
                                right.getTypeName());
            }
        }
    }

    @Override
    public RuntimeValue visit(LogicalExpressionNode node) throws TypeMismatchError {
        RuntimeValue left = node.getLeftOperand().accept(this);

        if (!left.isBool()) {
            throw new TypeMismatchError(filename, node.getPosition(),
                    "Invalid type. Expected bool in logical expression, got " + left.getTypeName());
        }

        if (node.getOperator() == LogicalOperator.AND) {
            if (!left.asBool()) {
                return new LsBool(false);
            }

            RuntimeValue right = node.getRightOperand().accept(this);
            if (!right.isBool()) {
                throw new TypeMismatchError(filename, node.getPosition(),
                "Invalid type. Expected bool in logical expression, got " + left.getTypeName());
            }

            return new LsBool(right.asBool());
        }
        else {
            if (left.asBool()) {
                return new LsBool(true);
            }

            RuntimeValue right = node.getRightOperand().accept(this);
            if (!right.isBool()) {
                throw new TypeMismatchError(filename, node.getPosition(),
                        "Expected bool in logical expression, got " + right.getTypeName());
            }

            return new LsBool(right.asBool());
        }
    }

    @Override
    public RuntimeValue visit(IfStatementNode node) throws TypeMismatchError {
        RuntimeValue condition = node.getIfCondition().accept(this);

        if (!condition.isBool()) {
            throw new TypeMismatchError(filename, node.getPosition(),
                "Expected bool condition in if statement, got " + condition.getTypeName());
        }

        if (condition.asBool()) {
            node.getIfBody().accept(this);
            return null;
        }

        List<ExpressionNode> elifConditions = node.getElifConditions();
        List<BlockNode> elifBlocks = node.getElifBlocks();

        for (int i = 0; i < elifConditions.size(); i++) {
            RuntimeValue elifCondition = elifConditions.get(i).accept(this);
            if (!elifCondition.isBool()) {
                throw new TypeMismatchError(filename, node.getPosition(),
                        "Expected bool condition in elif statement, got " + elifCondition.getTypeName());
            }

            if (elifCondition.asBool()) {
                elifBlocks.get(i).accept(this);
                return null;
            }
        }

        if (node.getElseBlock() != null) {
            node.getElseBlock().accept(this);
        }

        return null;
    }

    @Override
    public RuntimeValue visit(WhileStatementNode node) throws TypeMismatchError {
        while (true) {
            RuntimeValue condition = node.getCondition().accept(this);

            if (!condition.isBool())
                throw new TypeMismatchError(filename, node.getPosition(),
                        "Expected bool condition in while statement, got " + condition.getTypeName());

            if (!condition.asBool() || isReturning) break;

            node.getBody().accept(this);
        }
        return null;
    }

    @Override
    public RuntimeValue visit(PrimaryTypeNode node) {
        return new LsType(node.getName());
    }

    @Override
    public RuntimeValue visit(ListTypeNode node) {
        String innerType = node.getElementType().accept(this).getTypeName();
        return new LsType("List<" + innerType + ">");
    }

    @Override
    public RuntimeValue visit(TupleTypeNode node) {
        StringBuilder tupleString = new StringBuilder();
        for (TypeNode typeNode : node.getElementTypes()) {
            tupleString.append(typeNode.accept(this).getTypeName()).append(", ");
        }

        String types = tupleString.substring(0, tupleString.length() - 2);
        return new LsType("Tuple<" + types + ">");
    }

    @Override
    public RuntimeValue visit(DictTypeNode node) {
        String keyType = node.getKeyType().accept(this).getTypeName();
        String valueType = node.getValueType().accept(this).getTypeName();

        return new LsType("Dict<" + keyType + ", " + valueType + ">");
    }

    @Override
    public RuntimeValue visit(ListNode node) {
        List<RuntimeValue> elements = new ArrayList<>();

        for (ExpressionNode element : node.getElements()) {
            elements.add(element.accept(this));
        }

        return new LsList(elements);
    }

    @Override
    public RuntimeValue visit(TupleNode node) {
        List<RuntimeValue> elements = new ArrayList<>();

        for (ExpressionNode element : node.getElements()) {
            elements.add(element.accept(this));
        }

        return new LsTuple(elements);
    }

    @Override
    public RuntimeValue visit(DictNode node) {
        List<ExpressionNode> keys = node.getKeys();
        List<ExpressionNode> values = node.getValues();

        if (keys.isEmpty()) {
            return new LsDict(new HashMap<>());
        }

        RuntimeValue firstKey = keys.get(0).accept(this);
        RuntimeValue firstValue = values.get(0).accept(this);

        LsDict dict = new LsDict(firstKey.getTypeName(), firstValue.getTypeName());
        dict.add(firstKey, firstValue);

        for (int i = 1; i < keys.size(); i++) {
            RuntimeValue key = keys.get(i).accept(this);
            RuntimeValue value = values.get(i).accept(this);
            dict.add(key, value);
        }

        return dict;
    }

    private RuntimeValue executeDictSort(LsDict dict, RuntimeValue comparatorArgument, MethodCallNode node) {
        if (comparatorArgument.isString()) {
            comparatorArgument = new LsFuncid(comparatorArgument.toString());
        }

        if (!comparatorArgument.isFuncid()) {
            throw new TypeMismatchError(filename, node.getPosition(),
                    "Dict method 'sort' expects a funcid argument, got " +
                            comparatorArgument.getTypeName());
        }

        String functionName = comparatorArgument.asFuncid().getValue();
        FunctionDefinitionNode comparator = symbolTable.getFunction(functionName);

        return dict.sort((tuple1,  tuple2) -> {
            List<ParameterNode> parameters = comparator.getParameters();

            symbolTable.pushScope();
            symbolTable.declareVariable(parameters.get(0).getName().getName(), tuple1);
            symbolTable.declareVariable(parameters.get(1).getName().getName(), tuple2);

            RuntimeValue result = comparator.accept(this);
            symbolTable.popScope();

            returnValue = null;
            isReturning = false;

            return result.asBool();
        });
    }

    @Override
    public RuntimeValue visit(IndexCallNode node) {
        RuntimeValue object = node.getObject().accept(this);
        RuntimeValue index = node.getIndex().accept(this);
        if (object instanceof Indexable indexableObject) {
            try {
                return indexableObject.get(index);
            }
            catch (LinqScriptError error) {
                throw new RuntimeValueError(filename, node.getPosition(), error.getMessage());
            }
        }
        throw new InvalidObjectToIndexError(filename, node.getPosition(),
                "Cannot perform index operation on " + object.getTypeName());
    }

    @Override
    public RuntimeValue visit(ForEachStatementNode node) {
        RuntimeValue collection = node.getCollection().accept(this);

        if (collection instanceof LsIterable iterableCollection) {
            String iteratorName = node.getIteratorName().getName();

            for (RuntimeValue element : iterableCollection.getElements()) {
                if (isReturning) {
                    break;
                }

                symbolTable.pushScope();
                try {
                    symbolTable.declareVariable(iteratorName, element);
                    node.getBody().accept(this);
                }
                finally {
                    symbolTable.popScope();
                }
            }
        }
        return null;
    }

    @Override
    public RuntimeValue visit(FunctionCallStatementNode node) {
        node.getCall().accept(this);
        return null;
    }

    @Override
    public RuntimeValue visit(MethodCallStatementNode node) {
        node.getCall().accept(this);
        return null;
    }

    @Override
    public RuntimeValue visit(MethodCallNode node) {
        RuntimeValue object = node.getObject().accept(this);
        String methodName = node.getMethodIdentifier().getName();

        List<RuntimeValue> arguments = new ArrayList<>();
        for (ExpressionNode argument : node.getArguments()) {
            arguments.add(argument.accept(this));
        }

        if (object instanceof LsDict dict && methodName.equals("sort")) {
            return executeDictSort(dict, arguments.get(0), node);
        }

        return object.callMethod(methodName, arguments, node, filename);
    }

    @Override
    public RuntimeValue visit(ExpressionListNode node) {
        List<RuntimeValue> results = new ArrayList<>();
        for (ExpressionNode expression : node.getExpressions()) {
            results.add(expression.accept(this));
        }
        return new LsTuple(results);
    }

    @Override
    public RuntimeValue visit(OrderByNode node) {
        return null;
    }

    @Override
    public RuntimeValue visit(AggregateFunctionNode node) {
        return null;
    }

    @Override
    public RuntimeValue visit(LinqQueryNode node) {
        LsInt FIRST_ELEMENT_INDEX = new LsInt(0);
        LsInt SECOND_ELEMENT_INDEX = new LsInt(1);

        RuntimeValue source = node.getSource().accept(this);
        if (!(source instanceof LsDict dict)) {
            throw new LinqTypeError(filename, node.getPosition(),
                "Linq source object must be a Dict, got " + source.getTypeName());
        }

        List<LsTuple> tuples = dict.getTuplesForSorting();

        if (node.getCondition() != null) {
            List<LsTuple> filtered = new ArrayList<>();

            for (LsTuple tuple : tuples) {
                symbolTable.pushScope();
                symbolTable.declareVariable(node.getKeyName().getName(), (tuple.get(FIRST_ELEMENT_INDEX)));

                if (node.getValueName() != null) {
                    symbolTable.declareVariable(node.getValueName().getName(), tuple.get(SECOND_ELEMENT_INDEX));
                }
                RuntimeValue condition = node.getCondition().accept(this);
                symbolTable.popScope();

                if (!condition.isBool()) {
                    throw new LinqTypeError(filename, node.getPosition(),
                        "Where condition must return bool, got " + condition.getTypeName());
                }
                if (condition.asBool()) {
                    filtered.add(tuple);
                }
            }
            tuples = filtered;
        }

        if (node.getOrderBy() != null) {
            OrderByNode orderBy = (OrderByNode) node.getOrderBy();
            boolean isAscending = orderBy.isAscending();

            tuples.sort((tuple1, tuple2) -> {
                symbolTable.pushScope();
                symbolTable.declareVariable(node.getKeyName().getName(), tuple1.get(FIRST_ELEMENT_INDEX));

                if (node.getValueName() != null) {
                    symbolTable.declareVariable(node.getValueName().getName(), tuple1.get(SECOND_ELEMENT_INDEX));
                }

                RuntimeValue value1 = orderBy.getOrderColumn().accept(this);
                symbolTable.popScope();

                symbolTable.pushScope();
                symbolTable.declareVariable(node.getKeyName().getName(), tuple2.get(FIRST_ELEMENT_INDEX));

                if (node.getValueName() != null) {
                    symbolTable.declareVariable(node.getValueName().getName(), tuple2.get(SECOND_ELEMENT_INDEX));
                }

                RuntimeValue value2 = orderBy.getOrderColumn().accept(this);
                symbolTable.popScope();

                int comparison;
                if (value1.isInt() && value2.isInt()) {
                    comparison = Integer.compare(value1.asInt(), value2.asInt());
                }
                else if (value1.isFloat() && value2.isFloat()) {
                    comparison = Float.compare(value1.asFloat(), value2.asFloat());
                }
                else {
                    throw new LinqTypeError(filename, node.getPosition(),
                        "OrderBy value must be int or float type.");
                }

                if (isAscending) {
                    return comparison;
                }
                return -comparison;
            });
        }

        if (node.getTakeAmount() != null) {
            int take = node.getTakeAmount().getValue();
            if (take < tuples.size()) {
                tuples = tuples.subList(0, take);
            }
        }

        ExpressionNode selectResult = node.getSelectResult();

        if (selectResult instanceof AggregateFunctionNode aggregate) {
            return executeAggregate(aggregate, tuples, node);
        }

        List<RuntimeValue> resultList = new ArrayList<>();
        for (LsTuple tuple : tuples) {
            symbolTable.pushScope();
            symbolTable.declareVariable(node.getKeyName().getName(), tuple.get(FIRST_ELEMENT_INDEX));

            if (node.getValueName() != null) {
                symbolTable.declareVariable(node.getValueName().getName(), tuple.get(SECOND_ELEMENT_INDEX));
            }

            RuntimeValue selected = selectResult.accept(this);
            symbolTable.popScope();

            if (selected instanceof LsList list) {
                resultList.add(new LsTuple(list.getElements()));
            }
            else {
                resultList.add(selected);
            }
        }

        return new LsList(resultList);
    }

    private RuntimeValue executeAggregate(AggregateFunctionNode aggregateNode,
                                          List<LsTuple> tuples, LinqQueryNode node) {
        LsInt FIRST_ELEMENT_INDEX = new LsInt(0);
        LsInt SECOND_ELEMENT_INDEX = new LsInt(1);

        if (aggregateNode.getFunctionType() == TokenType.T_COUNT) {
            return new LsInt(tuples.size());
        }

        IdentifierNode column = aggregateNode.getArgument();

        List<RuntimeValue> columnValues = new ArrayList<>();
        for (LsTuple tuple : tuples) {
            symbolTable.pushScope();
            symbolTable.declareVariable(node.getKeyName().getName(), tuple.get(FIRST_ELEMENT_INDEX));

            if (node.getValueName() != null) {
                symbolTable.declareVariable(node.getValueName().getName(), tuple.get(SECOND_ELEMENT_INDEX));
            }

            columnValues.add(column.accept(this));
            symbolTable.popScope();
        }

        RuntimeValue first = columnValues.isEmpty() ? null : columnValues.get(0);
        if (first != null && !first.isInt() && !first.isFloat()) {
            throw new LinqTypeError(filename, aggregateNode.getPosition(),
                    "Cannot use '" + aggregateNode.getFunctionType() + "' on column of type "
                            + first.getTypeName());
        }

        if (aggregateNode.getFunctionType() == TokenType.T_SUM) {
            if (first != null && first.isInt()) {
                int sum = 0;

                for (RuntimeValue value : columnValues) {
                    sum += value.asInt();
                }
                return new LsInt(sum);
            }
            else {
                float sum = 0;

                for (RuntimeValue value : columnValues) {
                    sum += value.asFloat();
                }
                return new LsFloat(sum);
            }
        }

        if (aggregateNode.getFunctionType() == TokenType.T_MAX) {
            RuntimeValue max = columnValues.get(0);

            for (RuntimeValue value : columnValues) {
                if ((value.isInt() && value.asInt() > max.asInt()) || (value.isFloat() && value.asFloat() >
                        max.asFloat())) {
                    max = value;
                }
            }
            return max;
        }

        if (aggregateNode.getFunctionType() == TokenType.T_MIN) {
            RuntimeValue min = columnValues.get(0);

            for (RuntimeValue value : columnValues) {
                if ((value.isInt() && value.asInt() < min.asInt()) ||
                        (value.isFloat() && value.asFloat() < min.asFloat())) {
                    min = value;
                }
            }
            return min;
        }

        throw new InvalidAggregateFunctionError(filename, aggregateNode.getPosition(),
                "Unknown aggregate function: " + aggregateNode.getFunctionType());
    }
}
