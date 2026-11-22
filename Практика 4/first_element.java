import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int q = scanner.nextInt();

        int[] array = new int[n];
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        for (int i = 0; i < q; i++) {
            int x = scanner.nextInt();
            int position = lowerBound(array, x);

            if (position == n) {
                System.out.println(-1);
            } else {
                System.out.println(array[position]);
            }
        }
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
}
