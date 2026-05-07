package interpeter.visitor;

import parser.nodes.*;
import parser.nodes.expression_nodes.*;
import parser.nodes.literal_nodes.*;
import parser.nodes.literal_nodes.complex.DictNode;
import parser.nodes.literal_nodes.complex.ListNode;
import parser.nodes.literal_nodes.complex.TupleNode;
import parser.nodes.statements_nodes.*;

public interface Visitor<T> {
    T visit(BoolLitNode node);
    T visit(CharLitNode node);
    T visit(FloatLitNode node);
    T visit(FuncidLitNode node);
    T visit(IntLitNode node);
    T visit(StringLitNode node);
    T visit(ListNode node);
    T visit(TupleNode node);
    T visit(DictNode node);
    T visit(AdditiveExpressionNode node);
    T visit(FunctionCallNode node);
    T visit(IdentifierNode node);
    T visit(IndexCallNode node);
    T visit(LinqQueryNode node);
    T visit(LogicalExpressionNode node);
    T visit(MethodCallNode node);
    T visit(MultiplicativeExpressionNode node);
    T visit(OrderByNode node);
    T visit(RelationalExpressionNode node);
    T visit(UnaryExpressionNode node);
    T visit(AssignmentNode node);
    T visit(ForEachStatementNode node);
    T visit(IfStatementNode node);
    T visit(ReturnStatementNode node);
    T visit(VariableDeclarationNode node);
    T visit(WhileStatementNode node);
    T visit(AggregateFunctionNode node);
    T visit(BlockNode node);
    T visit(FunctionDefinitionNode node);
    T visit(ParameterNode node);
    T visit(ProgramNode node);
}
