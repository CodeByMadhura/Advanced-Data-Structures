import java.util.Arrays;

public class InsertIntoSortedArray {

    public static int[] insert(int[] arr, int key) {
        int n = arr.length;

        // Create new array with one extra space
        int[] result = new int[n + 1];

        // Copy original elements
        for (int i = 0; i < n; i++) {
            result[i] = arr[i];
        }

        int i = n - 1;

        // Shift elements to the right to make space
        while (i >= 0 && result[i] > key) {
            result[i + 1] = result[i];
            i--;
        }

        // Insert the element at correct position
        result[i + 1] = key;

        return result;
    }

    public static void main(String[] args) {
        int[] arr = {1, 3, 5, 7};
        int key = 4;

        int[] updated = insert(arr, key);
        System.out.println(Arrays.toString(updated));
    }
}