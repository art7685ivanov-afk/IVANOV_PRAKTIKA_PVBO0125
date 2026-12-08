package ru.mirea.блок5.task24.opt2;

public class FunctionalChair implements Chair {
    public int sum(int a, int b) {
        return a + b;
    }

    @Override
    public String getDescription() {
        return "Многофункциональный стул";
    }
}
