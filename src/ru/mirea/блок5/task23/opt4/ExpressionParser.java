package ru.mirea.блок5.task23.opt4;

public class ExpressionParser {
    private String source;
    private int position;

    public TripleExpression parse(String expression) {
        if (expression == null) {
            throw new ExpressionException("Выражение не задано");
        }
        source = expression;
        position = 0;

        TripleExpression result = parseExpression();
        skipWhitespace();
        if (position < source.length()) {
            throw new ExpressionException(
                    "Неожиданный символ '" + source.charAt(position) + "' в позиции " + position);
        }
        return result;
    }

    private TripleExpression parseExpression() {
        TripleExpression result = parseTerm();
        while (true) {
            skipWhitespace();
            if (match('+')) {
                result = new Add(result, parseTerm());
            } else if (match('-')) {
                result = new Subtract(result, parseTerm());
            } else {
                return result;
            }
        }
    }

    private TripleExpression parseTerm() {
        TripleExpression result = parseFactor();
        while (true) {
            skipWhitespace();
            if (match('*')) {
                result = new Multiply(result, parseFactor());
            } else if (match('/')) {
                result = new Divide(result, parseFactor());
            } else {
                return result;
            }
        }
    }

    private TripleExpression parseFactor() {
        skipWhitespace();
        if (match('-')) {
            return new Negate(parseFactor());
        }
        if (match('(')) {
            TripleExpression result = parseExpression();
            skipWhitespace();
            if (!match(')')) {
                throw new ExpressionException("Ожидалась закрывающая скобка");
            }
            return result;
        }
        if (position < source.length() && Character.isDigit(source.charAt(position))) {
            return parseConst();
        }
        if (position < source.length() && isVariable(source.charAt(position))) {
            return new Variable(String.valueOf(source.charAt(position++)));
        }
        throw new ExpressionException(
                position < source.length()
                        ? "Неожиданный символ '" + source.charAt(position) + "' в позиции " + position
                        : "Неожиданный конец выражения");
    }

    private TripleExpression parseConst() {
        int start = position;
        while (position < source.length() && Character.isDigit(source.charAt(position))) {
            position++;
        }
        String digits = source.substring(start, position);
        try {
            return new Const(Integer.parseInt(digits));
        } catch (NumberFormatException e) {
            throw new ExpressionException("Константа вне диапазона int: " + digits);
        }
    }

    private boolean isVariable(char c) {
        return c == 'x' || c == 'y' || c == 'z';
    }

    private boolean match(char expected) {
        if (position < source.length() && source.charAt(position) == expected) {
            position++;
            return true;
        }
        return false;
    }

    private void skipWhitespace() {
        while (position < source.length() && Character.isWhitespace(source.charAt(position))) {
            position++;
        }
    }
}
