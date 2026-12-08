package ru.mirea.блок5.task23.opt1;

public class Task23_1 {
    public static void main(String[] args) {
        System.out.println("=== ArrayQueue ===");
        ArrayQueue queue = new ArrayQueue();
        for (int i = 1; i <= 10; i++) {
            queue.enqueue(i);
        }
        System.out.println("Размер: " + queue.size());
        System.out.println("Первый элемент: " + queue.element());
        System.out.println("Извлечено: " + queue.dequeue());
        System.out.println("Извлечено: " + queue.dequeue());
        System.out.println("Размер после извлечения: " + queue.size());
        queue.enqueue(11);
        System.out.println("Первый элемент после добавления: " + queue.element());
        queue.clear();
        System.out.println("Пуста после clear: " + queue.isEmpty());

        System.out.println();
        System.out.println("=== ArrayQueueADT ===");
        ArrayQueueADT adt = new ArrayQueueADT();
        ArrayQueueADT.enqueue(adt, "one");
        ArrayQueueADT.enqueue(adt, "two");
        ArrayQueueADT.enqueue(adt, "three");
        System.out.println("Размер: " + ArrayQueueADT.size(adt));
        System.out.println("Первый элемент: " + ArrayQueueADT.element(adt));
        System.out.println("Извлечено: " + ArrayQueueADT.dequeue(adt));
        System.out.println("Размер после извлечения: " + ArrayQueueADT.size(adt));
        ArrayQueueADT.clear(adt);
        System.out.println("Пуста после clear: " + ArrayQueueADT.isEmpty(adt));

        System.out.println();
        System.out.println("=== ArrayQueueModule ===");
        ArrayQueueModule.enqueue(1.5);
        ArrayQueueModule.enqueue(2.5);
        System.out.println("Размер: " + ArrayQueueModule.size());
        System.out.println("Первый элемент: " + ArrayQueueModule.element());
        System.out.println("Извлечено: " + ArrayQueueModule.dequeue());
        ArrayQueueModule.clear();
        System.out.println("Пуста после clear: " + ArrayQueueModule.isEmpty());

        System.out.println();
        System.out.println("=== Проверка ошибок ===");
        try {
            queue.dequeue();
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            ArrayQueueADT.enqueue(adt, null);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }
}
