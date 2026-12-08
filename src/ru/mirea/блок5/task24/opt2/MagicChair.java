package ru.mirea.блок5.task24.opt2;

public class MagicChair implements Chair {
    public void doMagic() {
        System.out.println("Магический стул творит волшебство");
    }

    @Override
    public String getDescription() {
        return "Магический стул";
    }
}
