import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int q = scanner.nextInt();

        int[] prices = new int[n];
        for (int i = 0; i < n; i++) {
            prices[i] = scanner.nextInt();
        }

        SortedArray tickets = new SortedArray(prices);

        for (int i = 0; i < q; i++) {
            String command = scanner.next();

            switch (command) {
                case "ADD":
                    tickets.add(scanner.nextInt());
                    break;
                case "CONTAINS":
                    System.out.println(
                            tickets.contains(scanner.nextInt()) ? "YES" : "NO"
                    );
                    break;
                case "REMOVE":
                    tickets.remove(scanner.nextInt());
                    break;
                case "COUNT_RANGE":
                    int left = scanner.nextInt();
                    int right = scanner.nextInt();
                    System.out.println(tickets.countRange(left, right));
                    break;
                case "PRINT":
                    System.out.println(tickets);
                    break;
            }
        }
    }
}

class SortedArray {
    private int[] values;
    private int size;

    SortedArray(int[] initialValues) {
        size = initialValues.length;
        values = Arrays.copyOf(initialValues, Math.max(1, size));
        Arrays.sort(values, 0, size);
    }

    // Позиция первого элемента >= x.
    private int lowerBound(int x) {
        int left = 0;
        int right = size;

        while (left < right) {
            int middle = left + (right - left) / 2;

            if (values[middle] < x) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }

        return left;
    }

    // Позиция первого элемента > x.
    private int upperBound(int x) {
        int left = 0;
        int right = size;

        while (left < right) {
            int middle = left + (right - left) / 2;

            if (values[middle] <= x) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }

        return left;
    }

    void add(int x) {
        int position = lowerBound(x);

        if (size == values.length) {
            values = Arrays.copyOf(values, values.length * 2);
        }

        for (int i = size; i > position; i--) {
            values[i] = values[i - 1];
        }

        values[position] = x;
        size++;
    }

    boolean contains(int x) {
        int position = lowerBound(x);
        return position < size && values[position] == x;
    }

    void remove(int x) {
        int position = lowerBound(x);

        if (position == size || values[position] != x) {
            return;
        }

        for (int i = position; i < size - 1; i++) {
            values[i] = values[i + 1];
        }

        size--;
    }

    int countRange(int left, int right) {
        if (left > right) {
            return 0;
        }

        return upperBound(right) - lowerBound(left);
    }

    @Override
    public String toString() {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < size; i++) {
            if (i > 0) {
                result.append(' ');
            }
            result.append(values[i]);
        }

        return result.toString();
    }
}
