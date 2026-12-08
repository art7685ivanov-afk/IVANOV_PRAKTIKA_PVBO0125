package ru.mirea.блок5.task23.opt1;

public class ArrayQueueModule {
    private static final int MIN_CAPACITY = 8;
    private static Object[] elements = new Object[MIN_CAPACITY];
    private static int head = 0;
    private static int tail = 0;
    private static int size = 0;

    private ArrayQueueModule() {
    }

    public static void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Элемент не может быть null");
        }
        if (size == elements.length) {
            grow();
        }
        elements[tail] = element;
        tail = next(tail);
        size++;
    }

    public static Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return elements[head];
    }

    public static Object dequeue() {
        Object value = element();
        elements[head] = null;
        head = next(head);
        size--;
        if (size == 0) {
            head = 0;
            tail = 0;
        }
        return value;
    }

    public static int size() {
        return size;
    }

    public static boolean isEmpty() {
        return size == 0;
    }

    public static void clear() {
        elements = new Object[MIN_CAPACITY];
        head = 0;
        tail = 0;
        size = 0;
    }

    private static int next(int index) {
        return (index + 1) % elements.length;
    }

    private static void grow() {
        Object[] copy = new Object[elements.length * 2];
        for (int i = 0; i < size; i++) {
            copy[i] = elements[(head + i) % elements.length];
        }
        elements = copy;
        head = 0;
        tail = size;
    }
}
