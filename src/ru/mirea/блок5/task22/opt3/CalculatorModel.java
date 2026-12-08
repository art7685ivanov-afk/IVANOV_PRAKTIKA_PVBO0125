package ru.mirea.блок5.task22.opt3;

import ru.mirea.блок5.task22.opt2.RpnCalculator;

import java.util.ArrayList;
import java.util.List;

public class CalculatorModel {
    private final RpnCalculator calculator = new RpnCalculator();
    private final List<String> expression = new ArrayList<>();
    private String result = "";

    public void append(String text) {
        String last = expression.isEmpty() ? null : expression.get(expression.size() - 1);
        if (text.equals(".")) {
            if (last != null && isNumber(last)) {
                if (!last.contains(".")) {
                    expression.set(expression.size() - 1, last + ".");
                }
            } else {
                expression.add("0.");
            }
        } else if (last != null && isNumber(last) && isDigits(text)) {
            expression.set(expression.size() - 1, last + text);
        } else if (text.equals("(") && last != null && (isNumber(last) || last.equals(")"))) {
            expression.add("*");
            expression.add(text);
        } else {
            expression.add(text);
        }
        result = "";
    }

    public void insertOperator(String operator) {
        if (!expression.isEmpty() && isNumber(expression.get(expression.size() - 1))) {
            expression.add(operator);
            result = "";
        }
    }

    private static boolean isDigits(String text) {
        if (text.isEmpty()) {
            return false;
        }
        for (int i = 0; i < text.length(); i++) {
            if (!Character.isDigit(text.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public void toggleSign() {
        if (expression.isEmpty()) {
            expression.add("-");
        } else if (expression.get(expression.size() - 1).equals("-")) {
            expression.remove(expression.size() - 1);
            if (expression.size() >= 2
                    && expression.get(expression.size() - 1).equals("1")
                    && expression.get(expression.size() - 2).equals("*")) {
                expression.remove(expression.size() - 1);
                expression.remove(expression.size() - 1);
            }
        } else if (isNumber(expression.get(expression.size() - 1))) {
            expression.add("*");
            expression.add("-");
            expression.add("1");
            expression.add("*");
        }
        result = "";
    }

    public void clear() {
        expression.clear();
        result = "";
    }

    public void backspace() {
        if (expression.isEmpty()) {
            return;
        }
        String last = expression.get(expression.size() - 1);
        if (isNumber(last) && last.length() > 1) {
            expression.set(expression.size() - 1, last.substring(0, last.length() - 1));
        } else {
            expression.remove(expression.size() - 1);
        }
        result = "";
    }

    public void evaluate() {
        if (expression.isEmpty()) {
            return;
        }
        if (!isNumber(expression.get(expression.size() - 1))
                && !expression.get(expression.size() - 1).equals(")")) {
            result = "Ошибка: выражение не завершено";
            return;
        }
        try {
            List<String> rpn = calculator.toRpn(String.join(" ", expression));
            result = "= " + calculator.evaluate(rpn);
        } catch (IllegalArgumentException | ArithmeticException e) {
            result = "Ошибка: " + e.getMessage();
        }
    }

    public String getExpression() {
        return String.join(" ", expression);
    }

    public String getResult() {
        return result;
    }

    private static boolean isNumber(String token) {
        if (token.isEmpty() || token.equals(".")) {
            return false;
        }
        boolean hasDigit = false;
        int points = 0;
        for (int i = 0; i < token.length(); i++) {
            char c = token.charAt(i);
            if (Character.isDigit(c)) {
                hasDigit = true;
            } else if (c == '.') {
                points++;
            } else {
                return false;
            }
        }
        return hasDigit && points <= 1;
    }
}
