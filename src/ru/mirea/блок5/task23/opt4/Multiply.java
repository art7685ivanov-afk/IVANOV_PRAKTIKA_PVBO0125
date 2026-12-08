package ru.mirea.блок5.task23.opt4;

public class Multiply extends BinaryOperation {
    public Multiply(TripleExpression left, TripleExpression right) {
        super(left, right);
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return Math.multiplyExact(left.evaluate(x, y, z), right.evaluate(x, y, z));
    }

    @Override
    protected String operator() {
        return "*";
    }
}
