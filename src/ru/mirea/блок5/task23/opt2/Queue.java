package ru.mirea.блок5.task23.opt2;

public interface Queue {
    void enqueue(Object element);

    Object element();

    Object dequeue();

    int size();

    boolean isEmpty();

    void clear();
}
