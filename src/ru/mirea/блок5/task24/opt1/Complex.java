package ru.mirea.блок5.task24.opt1;

public class Complex {
    private final int real;
    private final int image;

    public Complex(int real, int image) {
        this.real = real;
        this.image = image;
    }

    public Complex() {
        this(0, 0);
    }

    public int getReal() {
        return real;
    }

    public int getImage() {
        return image;
    }

    @Override
    public String toString() {
        String imaginary = image == 1 ? "i" : image + "i";
        if (image == 0) {
            return String.valueOf(real);
        }
        if (real == 0) {
            return image == 1 ? "i" : image == -1 ? "-i" : imaginary;
        }
        return image > 0 ? real + "+" + imaginary : real + imaginary;
    }
}
