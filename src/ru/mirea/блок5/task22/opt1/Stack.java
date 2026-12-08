package ru.mirea.блок5.task22.opt1;

public class Stack<T> {
    private final Object[] elements;
    private final int capacity;
    private int top = -1;

    public Stack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Ёмкость стека должна быть положительной");
        }
        this.capacity = capacity;
        this.elements = new Object[capacity];
    }

    public void push(T value) {
        if (isFull()) {
            throw new IllegalStateException("Stack OverFlow");
        }
        elements[++top] = value;
    }

    @SuppressWarnings("unchecked")
    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Невозможно выполнить POP для пустого стека");
        }
        T value = (T) elements[top];
        elements[top--] = null;
        return value;
    }

    @SuppressWarnings("unchecked")
    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Стек пуст");
        }
        return (T) elements[top];
    }

    @SuppressWarnings("unchecked")
    public T get(int index) {
        checkIndex(index);
        return (T) elements[index];
    }

    public void set(int index, T value) {
        checkIndex(index);
        elements[index] = value;
    }

    public int size() {
        return top + 1;
    }

    public int capacity() {
        return capacity;
    }

    public boolean isEmpty() {
        return top == -1;
    }

    public boolean isFull() {
        return top == capacity - 1;
    }

    public void clear() {
        for (int i = 0; i <= top; i++) {
            elements[i] = null;
        }
        top = -1;
    }

    public void display() {
        System.out.print("Stack: ");
        for (int i = 0; i <= top; i++) {
            System.out.print(elements[i]);
            if (i < top) {
                System.out.print(", ");
            }
        }
        System.out.println();
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size()) {
            throw new IndexOutOfBoundsException(
                    "Недопустимая позиция: " + index);
        }
    }
}
