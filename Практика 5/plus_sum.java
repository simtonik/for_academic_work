import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] array = new int[n];

        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextInt();
        }

        int[] temporary = new int[n];

        long inversions = mergeSort(array, temporary, 0, n);

        System.out.println(inversions);
    }

    static long mergeSort(int[] array, int[] temporary, int left, int right) {
        if (right - left <= 1) {
            return 0; //тут
        }

        int middle = left + (right - left) / 2;

        long inversions = mergeSort(array, temporary, left, middle); //тут
        inversions += mergeSort(array, temporary, middle, right);//тут

        int i = left;
        int j = middle;
        int k = left;

        while (i < middle && j < right) {
            if (array[i] <= array[j]) { //тут
                temporary[k] = array[i];
                i++;
            } else {
                temporary[k] = array[j];
                j++;

                inversions += middle - i;
            }
            k++;
        }

        while (i < middle) {
            temporary[k] = array[i];
            i++;
            k++;
        }

        while (j < right) {
            temporary[k] = array[j];
            j++;
            k++;
        }

        for (int index = left; index < right; index++) {
            array[index] = temporary[index];
        }

        return inversions;
    }
}
