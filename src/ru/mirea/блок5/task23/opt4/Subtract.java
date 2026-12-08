package ru.mirea.блок5.task23.opt4;

public class Subtract extends BinaryOperation {
    public Subtract(TripleExpression left, TripleExpression right) {
        super(left, right);
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return Math.subtractExact(left.evaluate(x, y, z), right.evaluate(x, y, z));
    }

    @Override
    protected String operator() {
        return "-";
    }
}
