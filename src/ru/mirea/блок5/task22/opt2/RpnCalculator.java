package ru.mirea.блок5.task22.opt2;

import ru.mirea.блок5.task22.opt1.Stack;

public class RpnCalculator {
    public double evaluate(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Пустое выражение");
        }

        Stack<Double> stack = new Stack<>(Math.max(expression.split("\\s+").length, 1));
        for (String token : expression.trim().split("\\s+")) {
            processToken(token, stack);
        }

        if (stack.size() != 1) {
            throw new IllegalArgumentException(
                    "В выражении остались лишние операнды. В стеке: " + stack.size());
        }
        double result = stack.pop();
        if (!Double.isFinite(result)) {
            throw new ArithmeticException("Результат не является конечным числом");
        }
        return result;
    }

    private void processToken(String token, Stack<Double> stack) {
        if (token.length() == 1 && "+-*/".indexOf(token.charAt(0)) >= 0) {
            if (stack.size() < 2) {
                throw new IllegalArgumentException(
                        "Невозможно выполнить POP для пустого стека: операция " + token);
            }
            double second = stack.pop();
            double first = stack.pop();
            stack.push(apply(token.charAt(0), first, second));
            return;
        }

        try {
            stack.push(Double.parseDouble(token));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Недопустимый операнд: " + token);
        }
    }

    private double apply(char operator, double first, double second) {
        switch (operator) {
            case '+':
                return first + second;
            case '-':
                return first - second;
            case '*':
                return first * second;
            case '/':
                if (second == 0) {
                    throw new ArithmeticException("Деление на ноль");
                }
                return first / second;
            default:
                throw new IllegalArgumentException("Неизвестная операция: " + operator);
        }
    }
}
