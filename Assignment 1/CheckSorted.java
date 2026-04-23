public class CheckSorted {

    public static boolean isSorted(int[] arr, int index) {
        // Base case: if we reach last element
        if (index == arr.length - 1) {
            return true;
        }

        // If current element is greater than next → not sorted
        if (arr[index] > arr[index + 1]) {
            return false;
        }

        // Recursive call for next index
        return isSorted(arr, index + 1);
    }

    public static void main(String[] args) {
        int[] arr1 = {2, 4, 6, 8};
        int[] arr2 = {3, 5, 2, 9};

        System.out.println(isSorted(arr1, 0)); // true
        System.out.println(isSorted(arr2, 0)); // false
    }
}