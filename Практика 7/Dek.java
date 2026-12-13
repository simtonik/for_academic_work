import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        CircularDeque deque = new CircularDeque(1000);

        while (scanner.hasNextLine()) {
            String line = scanner.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("ERROR");
                continue;
            }

            String[] parts = line.split("\\s+");
            String command = parts[0];

            try {
                switch (command) {
                    case "EXIT":
                        requireCount(parts, 1);
                        return;

                    case "ADD_FIRST":
                        requireCount(parts, 2);
                        deque.addFirst(parts[1]);
                        break;

                    case "ADD_LAST":
                        requireCount(parts, 2);
                        deque.addLast(parts[1]);
                        break;

                    case "REMOVE_FIRST":
                        requireCount(parts, 1);
                        System.out.println(deque.removeFirst());
                        break;

                    case "REMOVE_LAST":
                        requireCount(parts, 1);
                        System.out.println(deque.removeLast());
                        break;

                    case "FIRST":
                        requireCount(parts, 1);
                        System.out.println(deque.first());
                        break;

                    case "LAST":
                        requireCount(parts, 1);
                        System.out.println(deque.last());
                        break;

                    case "GET":
                        requireCount(parts, 2);
                        int index = Integer.parseInt(parts[1]);
                        System.out.println(deque.get(index));
                        break;

                    case "SIZE":
                        requireCount(parts, 1);
                        System.out.println(deque.size());
                        break;

                    case "EMPTY":
                        requireCount(parts, 1);
                        System.out.println(deque.isEmpty() ? "YES" : "NO");
                        break;

                    default:
                        System.out.println("ERROR");
                }
            } catch (IllegalArgumentException | IllegalStateException e) {
                System.out.println("ERROR");
            }
        }
    }

    private static void requireCount(String[] parts, int expected) {
        if (parts.length != expected) {
            throw new IllegalArgumentException("Неверное количество аргументов");
        }
    }
}

class CircularDeque {
    private final String[] elements;
    private int firstIndex;
    private int size;

    CircularDeque(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Неверная вместимость");
        }

        elements = new String[capacity];
        firstIndex = 0;
        size = 0;
    }

    void addFirst(String value) {
        checkSpace();

        firstIndex = (firstIndex - 1 + elements.length) % elements.length;
        elements[firstIndex] = value;
        size++;
    }

    void addLast(String value) {
        checkSpace();

        int index = (firstIndex + size) % elements.length;
        elements[index] = value;
        size++;
    }

    String removeFirst() {
        checkNotEmpty();

        String value = elements[firstIndex];
        elements[firstIndex] = null;
        firstIndex = (firstIndex + 1) % elements.length;
        size--;

        return value;
    }

    String removeLast() {
        checkNotEmpty();

        int index = (firstIndex + size - 1) % elements.length;
        String value = elements[index];
        elements[index] = null;
        size--;

        return value;
    }

    String first() {
        checkNotEmpty();
        return elements[firstIndex];
    }

    String last() {
        checkNotEmpty();
        int index = (firstIndex + size - 1) % elements.length;
        return elements[index];
    }

    String get(int index) {
        if (index < 0 || index >= size) {
            throw new IllegalArgumentException("Индекс вне дека");
        }

        return elements[(firstIndex + index) % elements.length];
    }

    int size() {
        return size;
    }

    boolean isEmpty() {
        return size == 0;
    }

    private void checkSpace() {
        if (size == elements.length) {
            throw new IllegalStateException("Дек заполнен");
        }
    }

    private void checkNotEmpty() {
        if (isEmpty()) {
            throw new IllegalStateException("Дек пуст");
        }
    }
}
