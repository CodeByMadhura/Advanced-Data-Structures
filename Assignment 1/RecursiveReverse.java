public class RecursiveReverse {

    public static String reverse(String str) {
        // Base case
        if (str == null || str.length() <= 1) {
            return str;
        }

        // Recursive step
        return reverse(str.substring(1)) + str.charAt(0);
    }

    public static void main(String[] args) {
        String input = "recursion";
        String result = reverse(input);

        System.out.println("Reversed String: " + result);
    }
}