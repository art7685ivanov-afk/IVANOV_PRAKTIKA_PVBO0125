package ru.mirea.блок5.task23.opt4;

public class Add extends BinaryOperation {
    public Add(TripleExpression left, TripleExpression right) {
        super(left, right);
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return Math.addExact(left.evaluate(x, y, z), right.evaluate(x, y, z));
    }

    @Override
    protected String operator() {
        return "+";
    }
}
