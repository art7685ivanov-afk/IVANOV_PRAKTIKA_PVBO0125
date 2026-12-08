package ru.mirea.блок5.task23.opt2;

import java.util.Arrays;

public class ArrayQueue extends AbstractQueue {
    private static final int MIN_CAPACITY = 8;
    private Object[] elements = new Object[MIN_CAPACITY];
    private int head = 0;
    private int tail = 0;

    @Override
    protected void doEnqueue(Object element) {
        if (size == elements.length) {
            grow();
        }
        elements[tail] = element;
        tail = (tail + 1) % elements.length;
    }

    @Override
    protected Object doElement() {
        return elements[head];
    }

    @Override
    protected void doDequeue() {
        elements[head] = null;
        head = (head + 1) % elements.length;
        if (size - 1 == 0) {
            head = 0;
            tail = 0;
        }
    }

    @Override
    protected void doClear() {
        elements = new Object[MIN_CAPACITY];
        head = 0;
        tail = 0;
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

    @Override
    public String toString() {
        Object[] values = new Object[size];
        for (int i = 0; i < size; i++) {
            values[i] = elements[(head + i) % elements.length];
        }
        return Arrays.toString(values);
    }
}
