package ru.mirea.блок5.task24.opt2;

public class VictorianChair implements Chair {
    private final int age;

    public VictorianChair(int age) {
        if (age < 0) {
            throw new IllegalArgumentException("Возраст не может быть отрицательным");
        }
        this.age = age;
    }

    public int getAge() {
        return age;
    }

    @Override
    public String getDescription() {
        return "Викторианский стул, возраст " + age + " лет";
    }
}
