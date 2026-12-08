package ru.mirea.блок5.task23.opt3;

public class Task23_3 {
    public static void main(String[] args) {
        int x = args.length > 0 ? Integer.parseInt(args[0]) : 5;

        Expression quadratic = new Add(
                new Subtract(
                        new Multiply(new Variable("x"), new Variable("x")),
                        new Multiply(new Const(2), new Variable("x"))),
                new Const(1));

        Expression sample = new Subtract(
                new Multiply(new Const(2), new Variable("x")),
                new Const(3));

        System.out.println("x^2 - 2x + 1 = " + quadratic.toExpressionString());
        System.out.println("x = " + x + ", значение = " + quadratic.evaluate(x));

        System.out.println();
        System.out.println("Проверка примера из задания: " + sample.toExpressionString());
        System.out.println("x = 5, значение = " + sample.evaluate(5));

        System.out.println();
        System.out.println("Таблица значений x^2 - 2x + 1:");
        for (int i = 0; i <= 10; i++) {
            System.out.printf("x = %2d -> %d%n", i, quadratic.evaluate(i));
        }
    }
}
