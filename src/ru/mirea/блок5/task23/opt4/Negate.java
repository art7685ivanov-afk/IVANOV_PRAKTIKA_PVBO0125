package ru.mirea.блок5.task23.opt4;

public class Negate implements TripleExpression {
    private final TripleExpression expression;

    public Negate(TripleExpression expression) {
        this.expression = expression;
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return Math.negateExact(expression.evaluate(x, y, z));
    }

    @Override
    public String toExpressionString() {
        return "-" + expression.toExpressionString();
    }
}
