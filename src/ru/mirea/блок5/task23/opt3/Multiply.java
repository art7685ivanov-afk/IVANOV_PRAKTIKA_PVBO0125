package ru.mirea.блок5.task23.opt3;

public class Multiply extends BinaryOperation {
    public Multiply(Expression left, Expression right) {
        super(left, right);
    }

    @Override
    public int evaluate(int value) {
        return left.evaluate(value) * right.evaluate(value);
    }

    @Override
    protected String operator() {
        return "*";
    }
}
