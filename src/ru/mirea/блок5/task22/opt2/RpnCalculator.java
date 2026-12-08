package ru.mirea.блок5.task22.opt2;

import ru.mirea.блок5.task22.opt1.Stack;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public class RpnCalculator {
    public double evaluate(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Пустое выражение");
        }
        if (expression.trim().matches("\\S+(\\s+\\S+)*")) {
            String[] tokens = expression.trim().split("\\s+");
            if (isRpn(tokens)) {
                return evaluate(List.of(tokens));
            }
        }
        return evaluate(toRpn(expression));
    }

    private static boolean isRpn(String[] tokens) {
        boolean hasOperator = false;
        boolean hasSpace = tokens.length > 1;
        for (String token : tokens) {
            if (token.length() == 1 && isOperator(token.charAt(0))) {
                hasOperator = true;
            } else {
                try {
                    Double.parseDouble(token);
                } catch (NumberFormatException e) {
                    return false;
                }
            }
        }
        return hasSpace && hasOperator;
    }

    public double evaluate(List<String> rpn) {
        if (rpn == null || rpn.isEmpty()) {
            throw new IllegalArgumentException("Пустое выражение");
        }

        Stack<Double> stack = new Stack<>(Math.max(rpn.size(), 1));
        for (String token : rpn) {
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

    public List<String> toRpn(String expression) {
        if (expression == null || expression.isBlank()) {
            throw new IllegalArgumentException("Пустое выражение");
        }

        List<String> output = new ArrayList<>();
        Deque<Character> operators = new ArrayDeque<>();
        int position = 0;

        while (position < expression.length()) {
            char current = expression.charAt(position);

            if (Character.isWhitespace(current)) {
                position++;
            } else if (current == '(') {
                operators.push(current);
                position++;
            } else if (current == ')') {
                while (!operators.isEmpty() && operators.peek() != '(') {
                    output.add(String.valueOf(operators.pop()));
                }
                if (operators.isEmpty()) {
                    throw new IllegalArgumentException("Лишняя закрывающая скобка");
                }
                operators.pop();
                position++;
            } else if (isOperator(current)) {
                if (output.isEmpty() && current == '-') {
                    output.add("0");
                }
                while (!operators.isEmpty() && isOperator(operators.peek())
                        && priority(operators.peek()) >= priority(current)) {
                    output.add(String.valueOf(operators.pop()));
                }
                operators.push(current);
                position++;
            } else if (Character.isDigit(current) || current == '.') {
                int start = position;
                while (position < expression.length()
                        && (Character.isDigit(expression.charAt(position))
                        || expression.charAt(position) == '.')) {
                    position++;
                }
                output.add(expression.substring(start, position));
            } else {
                throw new IllegalArgumentException(
                        "Недопустимый символ '" + current + "' в позиции " + position);
            }
        }

        while (!operators.isEmpty()) {
            char operator = operators.pop();
            if (operator == '(') {
                throw new IllegalArgumentException("Не закрыта открывающая скобка");
            }
            output.add(String.valueOf(operator));
        }
        return output;
    }

    public static boolean isOperator(char symbol) {
        return "+-*/".indexOf(symbol) >= 0;
    }

    private static int priority(char operator) {
        return operator == '+' || operator == '-' ? 1 : 2;
    }

    private void processToken(String token, Stack<Double> stack) {
        if (token.length() == 1 && isOperator(token.charAt(0))) {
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
