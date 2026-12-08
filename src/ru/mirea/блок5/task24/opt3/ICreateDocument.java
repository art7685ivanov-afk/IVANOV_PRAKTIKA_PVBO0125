package ru.mirea.блок5.task24.opt3;

public interface ICreateDocument {
    IDocument createNew();

    IDocument createOpen(String name);
}
