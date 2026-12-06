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
        mergeSort(array, temporary, 0, n);

        StringBuilder result = new StringBuilder();

        for (int i = 0; i < n; i++) {
            if (i > 0) {
                result.append(' ');
            }
            result.append(array[i]);
        }

        System.out.println(result);
    }

    static void mergeSort(int[] array, int[] temporary, int left, int right) {
        if (right - left <= 1) {
            return;
        }

        int middle = left + (right - left) / 2;

        mergeSort(array, temporary, left, middle);
        mergeSort(array, temporary, middle, right);

        int i = left;   
        int j = middle; 
        int k = left;   

        while (i < middle && j < right) {
            if (array[i] <= array[j]) {
                temporary[k] = array[i];
                i++;
            } else {
                temporary[k] = array[j];
                j++;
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
    }
}
