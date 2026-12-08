package ru.mirea.блок5.task24.opt2;

public class Task24_2 {
    public static void main(String[] args) {
        AbstractChairFactory factory = new ChairFactory();
        Client client = new Client();

        VictorianChair victorian = factory.createVictorianChair();
        MagicChair magic = factory.createMagicChair();
        FunctionalChair functional = factory.createFunctionalChair();

        client.sit(victorian);
        client.sit(magic);
        client.sit(functional);

        System.out.println();
        System.out.println("Возраст викторианского стула: " + victorian.getAge());
        magic.doMagic();
        System.out.println("Сумма 2 и 3 на многофункциональном стуле: "
                + functional.sum(2, 3));

        try {
            new VictorianChair(-1);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
