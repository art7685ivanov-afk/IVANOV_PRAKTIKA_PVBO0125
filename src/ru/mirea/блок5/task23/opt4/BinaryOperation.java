package ru.mirea.блок5.task23.opt4;

public abstract class BinaryOperation implements TripleExpression {
    protected final TripleExpression left;
    protected final TripleExpression right;

    protected BinaryOperation(TripleExpression left, TripleExpression right) {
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
