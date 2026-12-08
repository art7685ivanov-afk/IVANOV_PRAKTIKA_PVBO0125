package ru.mirea.блок5.task22.opt2;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

public class Task22_2 {
    private static final String[] EXAMPLES = {
            "2 3 +",
            "2 3 * 4 5 * +",
            "2 3 + +",
            "1 2 + *",
            "4 0 /",
            "2 3 ab +"
    };

    public static void main(String[] args) {
        RpnCalculator calculator = new RpnCalculator();

        System.out.println("=== Проверка на тестах ===");
        Map<String, String> expected = new LinkedHashMap<>();
        expected.put("2 3 +", "5.0");
        expected.put("2 3 * 4 5 * +", "26.0");
        expected.put("2 3 + +", "ошибка");
        expected.put("1 2 + *", "ошибка");
        expected.put("4 0 /", "ошибка");
        expected.put("2 3 ab +", "ошибка");

        int passed = 0;
        for (String expression : EXAMPLES) {
            String result = describe(calculator, expression);
            boolean ok = isExpected(result, expected.get(expression));
            if (ok) {
                passed++;
            }
            System.out.printf("%-16s -> %-45s [%s]%n",
                    expression, result, ok ? "OK" : "FAIL");
        }
        System.out.printf("Пройдено тестов: %d из %d%n", passed, EXAMPLES.length);

        Scanner scanner = new Scanner(System.in);
        System.out.println();
        System.out.println("Введите выражение в RPN (пустая строка — выход):");
        while (true) {
            System.out.print("> ");
            if (!scanner.hasNextLine()) {
                break;
            }
            String line = scanner.nextLine().trim();
            if (line.isEmpty()) {
                break;
            }
            System.out.println(describe(calculator, line));
        }
        System.out.println("Работа завершена.");
    }

    private static boolean isExpected(String result, String should) {
        if ("ошибка".equals(should)) {
            return result.startsWith("Ошибка");
        }
        return result.equals("Результат: " + should);
    }

    private static String describe(RpnCalculator calculator, String expression) {
        try {
            return "Результат: " + calculator.evaluate(expression);
        } catch (IllegalArgumentException | ArithmeticException e) {
            return "Ошибка: " + e.getMessage();
        }
    }
}
