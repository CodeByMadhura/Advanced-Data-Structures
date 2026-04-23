import java.util.Arrays;

public class SelectionSortDescending {

    public static void selectionSortDesc(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int maxIndex = i;

            // Find index of maximum element
            for (int j = i + 1; j < n; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }

            // Swap current element with maximum element
            int temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
        }
    }

    public static void main(String[] args) {
        int[] arr = {3, 5, 1, 2};

        selectionSortDesc(arr);

        System.out.println(Arrays.toString(arr));
    }
}