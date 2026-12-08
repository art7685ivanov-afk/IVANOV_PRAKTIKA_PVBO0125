package ru.mirea.блок5.task23.opt1;

public class ArrayQueue {
    private static final int MIN_CAPACITY = 8;
    private Object[] elements = new Object[MIN_CAPACITY];
    private int head = 0;
    private int tail = 0;
    private int size = 0;

    public void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Элемент не может быть null");
        }
        if (size == elements.length) {
            grow();
        }
        elements[tail] = element;
        tail = (tail + 1) % elements.length;
        size++;
    }

    public Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elements[head];
    }

    public Object dequeue() {
        Object value = element();
        elements[head] = null;
        head = (head + 1) % elements.length;
        size--;
        if (size == 0) {
            head = 0;
            tail = 0;
        }
        return value;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void clear() {
        elements = new Object[MIN_CAPACITY];
        head = 0;
        tail = 0;
        size = 0;
    }

    private void grow() {
        Object[] copy = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) {
            copy[i] = elements[(head + i) % elements.length];
        }
        elements = copy;
        head = 0;
        tail = size;
    }
}
