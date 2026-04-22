package recursion;
import java.util.Arrays;

public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {4, 3, 2, 1};
        bubble(arr, arr.length, 0);
        System.out.println(Arrays.toString(arr));
    }

    private static void bubble(int[] arr, int i, int j) {
        if (i == 0) return;

        if (j < i - 1) {
            if (arr[j] > arr[j + 1]) {
                int temp = arr[j];
                arr[j] = arr[j + 1];
                arr[j + 1] = temp;
            }
            bubble(arr, i, j + 1); // always continue
        } else {
            bubble(arr, i - 1, 0);
        }
    }
}
