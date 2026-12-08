package ru.mirea.блок5.task23.opt4;

public class Task23_4 {
    private static final String[] EXAMPLES = {
            "x * (y - 2) * z + 1",
            "-(x + y) * 2",
            "1000000 * x * x * x * x * x / (x - 1)",
            "x + y + z",
            "x + ",
            "(x + y",
            "x + w",
            "2 ** 3"
    };

    public static void main(String[] args) {
        ExpressionParser parser = new ExpressionParser();

        System.out.println("=== Разбор выражений ===");
        for (String example : EXAMPLES) {
            try {
                TripleExpression expression = parser.parse(example);
                System.out.println(example + "  ->  " + expression.toExpressionString());
            } catch (ExpressionException e) {
                System.out.println(example + "  ->  Ошибка: " + e.getMessage());
            }
        }

        System.out.println();
        System.out.println("=== x * (y - 2) * z + 1 при x=2, y=5, z=3 ===");
        TripleExpression example = parser.parse("x * (y - 2) * z + 1");
        System.out.println("Значение: " + example.evaluate(2, 5, 3));

        System.out.println();
        System.out.println("=== Таблица для 1000000 * x^5 / (x - 1) ===");
        TripleExpression table = parser.parse("1000000 * x * x * x * x * x / (x - 1)");
        System.out.printf("%4s %14s%n", "x", "f");
        for (int x = 0; x <= 10; x++) {
            String value;
            try {
                value = String.valueOf(table.evaluate(x, 0, 0));
            } catch (ArithmeticException e) {
                value = e.getMessage();
            }
            System.out.printf("%4d %14s%n", x, value);
        }
    }
}
