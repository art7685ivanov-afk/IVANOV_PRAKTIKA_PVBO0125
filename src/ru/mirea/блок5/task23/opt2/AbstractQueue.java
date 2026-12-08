package ru.mirea.блок5.task23.opt2;

public abstract class AbstractQueue implements Queue {
    protected int size;

    @Override
    public void enqueue(Object element) {
        if (element == null) {
            throw new IllegalArgumentException("Элемент не может быть null");
        }
        doEnqueue(element);
        size++;
    }

    @Override
    public Object element() {
        if (isEmpty()) {
            throw new IllegalStateException("Очередь пуста");
        }
        return doElement();
    }

    @Override
    public Object dequeue() {
        Object value = element();
        doDequeue();
        size--;
        return value;
    }

    @Override
    public int size() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return size == 0;
    }

    @Override
    public void clear() {
        doClear();
        size = 0;
    }

    protected abstract void doEnqueue(Object element);

    protected abstract Object doElement();

    protected abstract void doDequeue();

    protected abstract void doClear();
}
