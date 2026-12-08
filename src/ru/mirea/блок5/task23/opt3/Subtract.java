package ru.mirea.блок5.task23.opt3;

public class Subtract extends BinaryOperation {
    public Subtract(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    public int evaluate(int value) {
        return left.evaluate(value) - right.evaluate(value);
    }

    @Override
    protected String operator() {
        return "-";
    }
}
