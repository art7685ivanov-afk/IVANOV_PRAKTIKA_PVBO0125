package ru.mirea.блок5.task23.opt1;

public class ArrayQueueADT {
    private static final int MIN_CAPACITY = 8;
    private Object[] elements = new Object[MIN_CAPACITY];
    private int head = 0;
    private int tail = 0;
    private int size = 0;

    public static void enqueue(ArrayQueueADT queue, Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Элемент не может быть null");
        }
        if (queue.size == queue.elements.length) {
            grow(queue);
        }
        queue.elements[queue.tail] = element;
        queue.tail = next(queue, queue.tail);
        queue.size++;
    }

    public static Object element(ArrayQueueADT queue) {
        if (isEmpty(queue)) {
            throw new IllegalStateException("Очередь пуста");
        }
        return queue.elements[queue.head];
    }

    public static Object dequeue(ArrayQueueADT queue) {
        Object value = element(queue);
        queue.elements[queue.head] = null;
        queue.head = next(queue, queue.head);
        queue.size--;
        if (queue.size == 0) {
            queue.head = 0;
            queue.tail = 0;
        }
        return value;
    }

    public static int size(ArrayQueueADT queue) {
        return queue.size;
    }

    public static boolean isEmpty(ArrayQueueADT queue) {
        return queue.size == 0;
    }

    public static void clear(ArrayQueueADT queue) {
        queue.elements = new Object[MIN_CAPACITY];
        queue.head = 0;
        queue.tail = 0;
        queue.size = 0;
    }

    private static int next(ArrayQueueADT queue, int index) {
        return (index + 1) % queue.elements.length;
    }

    private static void grow(ArrayQueueADT queue) {
        Object[] copy = new Object[queue.elements.length * 2];
        for (int i = 0; i < queue.size; i++) {
            copy[i] = queue.elements[(queue.head + i) % queue.elements.length];
        }
        queue.elements = copy;
        queue.head = 0;
        queue.tail = queue.size;
    }
}
