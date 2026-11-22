import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }
        long comparisons = 0;
        long shifts = 0;
        long insertions = 0;

        for (int i = 1; i < n; i++) {
            int current = array[i];
            int j = i - 1;

            while (j >= 0) {
                comparisons++;

                if (array[j] <= current) {
                    break;
                }
                array[j + 1] = array[j];
                shifts++;
                j--;
            }

            array[j + 1] = current;
            insertions++;
        }

        StringBuilder result = new StringBuilder();
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                result.append(' ');
            }
            result.append(array[i]);
        }

        System.out.println(result);
        System.out.println(comparisons + " " + shifts + " " + insertions);
    }
}
