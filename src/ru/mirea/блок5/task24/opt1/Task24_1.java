package ru.mirea.блок5.task24.opt1;

public class Task24_1 {
    public static void main(String[] args) {
        ComplexAbstractFactory factory = new ConcreteFactory();

        Complex zero = factory.createComplex();
        Complex number = factory.createComplex(3, -4);
        Complex imaginary = factory.createComplex(0, 2);
        Complex realOnly = factory.createComplex(7, 0);

        System.out.println("Нулевое комплексное число: " + zero);
        System.out.println("Число с параметрами: " + number);
        System.out.println("Чисто мнимое: " + imaginary);
        System.out.println("Действительное: " + realOnly);

        System.out.println();
        System.out.println("Части числа " + number + ": real = "
                + number.getReal() + ", image = " + number.getImage());
    }
}
