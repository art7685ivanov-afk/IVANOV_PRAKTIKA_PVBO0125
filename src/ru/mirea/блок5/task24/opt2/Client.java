package ru.mirea.блок5.task24.opt2;

public class Client {
    private Chair chair;

    public void sit(Chair chair) {
        this.chair = chair;
        System.out.println("Клиент сидит: " + chair.getDescription());
    }

    public Chair getChair() {
        return chair;
    }
}
