package ru.mirea.блок5.task24.opt3;

public class CreateTextDocument implements ICreateDocument {
    @Override
    public IDocument createNew() {
        return new TextDocument();
    }

    @Override
    public IDocument createOpen(String name) {
        TextDocument document = new TextDocument();
        document.open(name);
        return document;
    }
}
