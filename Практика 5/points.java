import java.util.Arrays;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int m = scanner.nextInt(); 

        int[] starts = new int[n];
        int[] ends = new int[n];

        for (int i = 0; i < n; i++) {
            starts[i] = scanner.nextInt();
            ends[i] = scanner.nextInt();
        }

        Arrays.sort(starts);
        Arrays.sort(ends);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < m; i++) {
            int x = scanner.nextInt();

            int started = upperBound(starts, x);
            int finished = lowerBound(ends, x);
            int covering = started - finished;

            if (i > 0) {
                result.append(' ');
            }
            result.append(covering);
        }

        System.out.println(result);
    }


    static int lowerBound(int[] array, int x) {
        int left = 0;
        int right = array.length;

        while (left < right) {
            int middle = left + (right - left) / 2;

            if (array[middle] < x) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }

        return left;
    }

    static int upperBound(int[] array, int x) {
        int left = 0;
        int right = array.length;

        while (left < right) {
            int middle = left + (right - left) / 2;

            if (array[middle] <= x) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }

        return left;
    }
}
