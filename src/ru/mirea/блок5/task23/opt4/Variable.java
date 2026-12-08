package ru.mirea.блок5.task23.opt4;

public class Variable implements TripleExpression {
    private final String name;

    public Variable(String name) {
        if (!"x".equals(name) && !"y".equals(name) && !"z".equals(name)) {
            throw new IllegalArgumentException("Неизвестная переменная: " + name);
        }
        this.name = name;
    }

    @Override
    public int evaluate(int x, int y, int z) {
        return switch (name) {
            case "x" -> x;
            case "y" -> y;
            default -> z;
        };
    }

    @Override
    public String toExpressionString() {
        return name;
    }
}
