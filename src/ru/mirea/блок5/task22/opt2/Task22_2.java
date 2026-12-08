package ru.mirea.блок5.task22.opt2;

import java.util.Scanner;

public class Task22_2 {
    private static final String[] RPN_EXAMPLES = {
            "2 3 +",
            "2 3 * 4 5 * +",
            "2 3 + +",
            "1 2 + *",
            "4 0 /",
            "2 3 ab +"
    };

    private static final String[] INFIX_EXAMPLES = {
            "2+3",
            "2*3+4*5",
            "2*(3+4)",
            "7*1",
            "(2+3)*4-10/2",
            "2+",
            "(2+3"
    };

    public static void main(String[] args) {
        RpnCalculator calculator = new RpnCalculator();

        System.out.println("=== Тесты RPN ===");
        String[] expectedRpn = {"5.0", "26.0", "ошибка", "ошибка", "ошибка", "ошибка"};
        int passed = 0;
        for (int i = 0; i < RPN_EXAMPLES.length; i++) {
            String result = describe(calculator, RPN_EXAMPLES[i]);
            boolean ok = isExpected(result, expectedRpn[i]);
            if (ok) {
                passed++;
            }
            System.out.printf("%-16s -> %-45s [%s]%n",
                    RPN_EXAMPLES[i], result, ok ? "OK" : "FAIL");
        }
        System.out.printf("Пройдено тестов RPN: %d из %d%n", passed, RPN_EXAMPLES.length);

        System.out.println();
        System.out.println("=== Тесты инфиксной записи ===");
        String[] expectedInfix = {"5.0", "26.0", "14.0", "7.0", "15.0", "ошибка", "ошибка"};
        passed = 0;
        for (int i = 0; i < INFIX_EXAMPLES.length; i++) {
            String result = describe(calculator, INFIX_EXAMPLES[i]);
            boolean ok = isExpected(result, expectedInfix[i]);
            if (ok) {
                passed++;
            }
            System.out.printf("%-16s -> %-45s [%s]%n",
                    INFIX_EXAMPLES[i], result, ok ? "OK" : "FAIL");
        }
        System.out.printf("Пройдено тестов инфиксной записи: %d из %d%n",
                passed, INFIX_EXAMPLES.length);

        Scanner scanner = new Scanner(System.in);
        System.out.println();
        System.out.println("Введите выражение (пустая строка — выход):");
        System.out.println("поддерживаются обе записи: 2 + 3 * 4  и  2 3 4 * +");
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
