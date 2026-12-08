package ru.mirea.блок5.task23.opt3;

public class Variable implements Expression {
    private final String name;

    public Variable(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    @Override
    public int evaluate(int value) {
        return value;
    }

    @Override
    public String toExpressionString() {
        return name;
    }
}
