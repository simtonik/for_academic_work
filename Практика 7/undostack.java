public class UndoStack {
    private final String[] elements;
    private int top;
    private int size;

    public UndoStack(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException(
                    "Вместимость должна быть положительной"
            );
        }

        elements = new String[capacity];
        top = 0;
        size = 0;
    }

    public void push(String command) {
        if (command == null || command.isEmpty()
                || command.chars().anyMatch(Character::isWhitespace)) {
            throw new IllegalArgumentException(
                    "Команда должна быть непустой строкой без пробелов"
            );
        }

        if (isFull()) {
            throw new IllegalStateException("Стек заполнен");
        }

        // top указывает на место для следующего элемента.
        elements[top] = command;
        top = (top + 1) % elements.length;
        size++;
    }

    public String pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Стек пуст");
        }

        top = (top - 1 + elements.length) % elements.length;
        String command = elements[top];
        elements[top] = null;
        size--;

        return command;
    }

    public String top() {
        if (isEmpty()) {
            throw new IllegalStateException("Стек пуст");
        }

        int lastIndex = (top - 1 + elements.length) % elements.length;
        return elements[lastIndex];
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public boolean isFull() {
        return size == elements.length;
    }
}
