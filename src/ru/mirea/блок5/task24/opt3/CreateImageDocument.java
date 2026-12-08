package ru.mirea.блок5.task24.opt3;

public class CreateImageDocument implements ICreateDocument {
    @Override
    public IDocument createNew() {
        return new ImageDocument();
    }

    @Override
    public IDocument createOpen(String name) {
        ImageDocument document = new ImageDocument();
        document.open(name);
        return document;
    }
}
