package ru.mirea.блок5.task23.opt3;

public class Const implements Expression {
    private final int value;

    public Const(int value) {
        this.value = value;
    }

    @Override
    public int evaluate(int value) {
        return this.value;
    }

    @Override
    public String toExpressionString() {
        return String.valueOf(value);
    }
}
