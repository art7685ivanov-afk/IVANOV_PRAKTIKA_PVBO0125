package ru.mirea.блок5.task22.opt3;

import ru.mirea.блок5.task22.opt2.RpnCalculator;

public class CalculatorModel {
    private final RpnCalculator calculator = new RpnCalculator();
    private String expression = "";
    private String result = "";

    public void append(String text) {
        expression += text;
        result = "";
    }

    public void clear() {
        expression = "";
        result = "";
    }

    public void backspace() {
        if (!expression.isEmpty()) {
            expression = expression.substring(0, expression.length() - 1);
        }
        result = "";
    }

    public void evaluate() {
        if (expression.isBlank()) {
            result = "";
            return;
        }
        try {
            result = "= " + calculator.evaluate(expression);
        } catch (IllegalArgumentException | ArithmeticException e) {
            result = "Ошибка: " + e.getMessage();
        }
    }

    public String getExpression() {
        return expression;
    }

    public String getResult() {
        return result;
    }
}
