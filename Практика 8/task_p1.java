public class IntMinHeap {
    private int[] elements;
    private int size;

    public IntMinHeap() {
        elements = new int[4];
        size = 0;
    }

    public void add(int value) {
        if (size == elements.length) {
            grow();
        }

        int index = size;
        elements[index] = value;
        size++;

        while (index > 0) {
            int parent = (index - 1) / 2;

            if (elements[parent] <= elements[index]) {
                break;
            }

            swap(parent, index);
            index = parent;
        }
    }

    public int peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Куча пуста");
        }

        return elements[0];
    }

    public int removeMin() {
        if (isEmpty()) {
            throw new IllegalStateException("Куча пуста");
        }

        int minimum = elements[0];
        size--;

        if (size > 0) {
            elements[0] = elements[size];

            int index = 0;

            while (true) {
                int left = 2 * index + 1;
                int right = 2 * index + 2;
                int smallest = index;

                if (left < size && elements[left] < elements[smallest]) {
                    smallest = left;
                }

                if (right < size && elements[right] < elements[smallest]) {
                    smallest = right;
                }

                if (smallest == index) {
                    break;
                }

                swap(index, smallest);
                index = smallest;
            }
        }

        return minimum;
    }

    public int size() {
        return size;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    private void grow() {
        int[] larger = new int[elements.length * 2];

        for (int i = 0; i < size; i++) {
            larger[i] = elements[i];
        }

        elements = larger;
    }

    private void swap(int first, int second) {
        int temporary = elements[first];
        elements[first] = elements[second];
        elements[second] = temporary;
    }
}
