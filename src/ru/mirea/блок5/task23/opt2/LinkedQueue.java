package ru.mirea.блок5.task23.opt2;

import java.util.Arrays;

public class LinkedQueue extends AbstractQueue {
    private static class Node {
        private final Object value;
        private Node next;

        private Node(Object value, Node next) {
            this.value = value;
            this.next = next;
        }
    }

    private Node head;
    private Node tail;

    @Override
    protected void doEnqueue(Object element) {
        Node node = new Node(element, null);
        if (tail == null) {
            head = node;
        } else {
            tail.next = node;
        }
        tail = node;
    }

    @Override
    protected Object doElement() {
        return head.value;
    }

    @Override
    protected void doDequeue() {
        head = head.next;
        if (head == null) {
            tail = null;
        }
    }

    @Override
    protected void doClear() {
        head = null;
        tail = null;
    }

    @Override
    public String toString() {
        Object[] values = new Object[size];
        Node current = head;
        for (int i = 0; i < size; i++) {
            values[i] = current.value;
            current = current.next;
        }
        return Arrays.toString(values);
    }
}
