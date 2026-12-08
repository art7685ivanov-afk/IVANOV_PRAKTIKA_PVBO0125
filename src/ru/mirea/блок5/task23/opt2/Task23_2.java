package ru.mirea.блок5.task23.opt2;

public class Task23_2 {
    public static void main(String[] args) {
        System.out.println("=== LinkedQueue ===");
        Queue linked = new LinkedQueue();
        fillAndPrint(linked);

        System.out.println();
        System.out.println("=== ArrayQueue ===");
        Queue array = new ArrayQueue();
        fillAndPrint(array);

        System.out.println();
        System.out.println("=== Проверка ошибок ===");
        try {
            linked.dequeue();
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
        try {
            array.enqueue(null);
        } catch (IllegalArgumentException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private static void fillAndPrint(Queue queue) {
        for (int i = 1; i <= 12; i++) {
            queue.enqueue(i);
        }
        System.out.println("Очередь: " + queue);
        System.out.println("Размер: " + queue.size());
        System.out.println("Первый элемент: " + queue.element());
        System.out.println("Извлечено: " + queue.dequeue());
        System.out.println("Извлечено: " + queue.dequeue());
        System.out.println("Очередь после извлечения: " + queue);
        System.out.println("Размер: " + queue.size());
        queue.clear();
        System.out.println("Пуста после clear: " + queue.isEmpty());
    }
}
