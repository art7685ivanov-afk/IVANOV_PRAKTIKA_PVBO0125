package ru.mirea.блок5.task24.opt3;

public interface IDocument {
    String getType();

    String getName();

    void open(String name);

    void save();

    void close();
}
