package ru.mirea.блок5.task24.opt3;

public class CreateMusicDocument implements ICreateDocument {
    @Override
    public IDocument createNew() {
        return new MusicDocument();
    }

    @Override
    public IDocument createOpen(String name) {
        MusicDocument document = new MusicDocument();
        document.open(name);
        return document;
    }
}
