package ru.mirea.блок5.task23.opt3;

public abstract class BinaryOperation implements Expression {
    protected final Expression left;
    protected final Expression right;

    protected BinaryOperation(Expression left, Expression right) {
        this.left = left;
        this.right = right;
    }

    protected abstract String operator();

    @Override
    public String toExpressionString() {
        return "(" + left.toExpressionString() + " " + operator() + " "
                + right.toExpressionString() + ")";
    }
}
