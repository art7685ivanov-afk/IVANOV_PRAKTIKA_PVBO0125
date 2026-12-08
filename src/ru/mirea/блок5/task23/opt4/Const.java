package ru.mirea.блок5.task23.opt4;

public class Const implements TripleExpression {
    private final int value;

    public Const(int value) {
        this.value = value;
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return value;
    }

    @Override
    public String toExpressionString() {
        return String.valueOf(value);
    }
}
