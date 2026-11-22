import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        long swaps = 0;

        for (int end = n - 1; end > 0; end--) {
            boolean changed = false;

            for (int i = 0; i < end; i++) {
                if (array[i] > array[i + 1]) {
                    int temporary = array[i];
                    array[i] = array[i + 1];
                    array[i + 1] = temporary;

                    swaps++;
                    changed = true;
                }
            }

            if (!changed) {
                break;
            }
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                result.append(' ');
            }
            result.append(array[i]);
        }

        System.out.println(result);
        System.out.println(swaps);
    }
}
