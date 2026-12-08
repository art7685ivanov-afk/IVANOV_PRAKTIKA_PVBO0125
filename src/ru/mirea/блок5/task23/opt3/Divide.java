package ru.mirea.блок5.task23.opt3;

public class Divide extends BinaryOperation {
    public Divide(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    public int evaluate(int value) {
        int divisor = right.evaluate(value);
        if (divisor == 0) {
            throw new ArithmeticException("division by zero");
        }
        return left.evaluate(value) / divisor;
    }

    @Override
    protected String operator() {
        return "/";
    }
}
