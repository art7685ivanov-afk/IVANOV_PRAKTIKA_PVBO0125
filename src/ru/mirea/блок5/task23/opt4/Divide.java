package ru.mirea.блок5.task23.opt4;

public class Divide extends BinaryOperation {
    public Divide(TripleExpression left, TripleExpression right) {
        super(left, right);
    }

    @Override
    public int evaluate(int x, int y, int z) {
        int divisor = right.evaluate(x, y, z);
        if (divisor == 0) {
            throw new ArithmeticException("division by zero");
        }
        return left.evaluate(x, y, z) / divisor;
    }

    @Override
    protected String operator() {
        return "/";
    }
}
