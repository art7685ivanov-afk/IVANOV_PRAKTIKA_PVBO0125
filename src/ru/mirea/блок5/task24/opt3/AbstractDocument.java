package ru.mirea.блок5.task24.opt3;

public abstract class AbstractDocument implements IDocument {
    private String name = "Без имени";
    private boolean opened;

    @Override
    public String getName() {
        return name;
    }

    @Override
    public void open(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Имя файла не задано");
        }
        this.name = name;
        this.opened = true;
        System.out.println(getType() + " открыт: " + name);
    }

    @Override
    public void save() {
        if (!opened) {
            throw new IllegalStateException("Нельзя сохранить неоткрытый документ");
        }
        System.out.println(getType() + " сохранён: " + name);
    }

    @Override
    public void close() {
        if (opened) {
            System.out.println(getType() + " закрыт: " + name);
        }
        opened = false;
        name = "Без имени";
    }

    protected boolean isOpened() {
        return opened;
    }

    @Override
    public String toString() {
        return getType() + " (" + name + ")";
    }
}
