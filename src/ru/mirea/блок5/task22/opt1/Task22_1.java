package ru.mirea.блок5.task22.opt1;

public class Task22_1 {
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>(5);

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.display();

        System.out.println("Вершина: " + stack.peek());
        System.out.println("Размер: " + stack.size());

        System.out.println("Извлечено: " + stack.pop());
        stack.display();

        stack.set(0, 10);
        System.out.println("Элемент в позиции 0: " + stack.get(0));
        stack.display();

        try {
            stack.pop();
            stack.pop();
            stack.pop();
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            stack.push(1);
            stack.push(2);
            stack.push(3);
            stack.push(4);
            stack.push(5);
            stack.push(6);
        } catch (IllegalStateException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        stack.clear();
        System.out.println("Стек пуст: " + stack.isEmpty());
    }
}
