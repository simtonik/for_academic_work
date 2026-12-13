import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int k = scanner.nextInt();

        if (n < 0 || k < 0 || k > n) {
            throw new IllegalArgumentException("Нужно 0 <= k <= n");
        }

        IntMinHeap heap = new IntMinHeap();

        for (int i = 0; i < n; i++) {
            heap.add(scanner.nextInt());
        }

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < k; i++) {
            if (i > 0) {
                result.append(' ');
            }

            result.append(heap.removeMin());
        }

        System.out.println(result);
    }
}
