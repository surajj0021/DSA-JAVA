package recursion;

import java.util.Arrays;

public class Permutation2 {

    static void permute(int[] arr, int index) {
        if (index == arr.length) {
            System.out.println(Arrays.toString(arr));
            return;
        }

        for (int i = index; i < arr.length; i++) {
            // swap
            swap(arr, index, i);

            // recursion
            permute(arr, index + 1);

            // backtrack
            swap(arr, index, i);
        }
    }

    static void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        permute(arr, 0);
    }
}

//TC O(n!)
// SC AS=O(n) o/p S=O(n × n!)