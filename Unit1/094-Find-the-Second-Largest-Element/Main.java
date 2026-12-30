public class Main {
    public static void main(String[] args) {
        int[] arr = {12, 35, 1, 10, 35, 34};
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int x : arr) {
            if (x > first) {
                 second = first;
                 first = x;
            } else if (x > second && x != first) {
                 second = x;
            }
        }
        if (second == Integer.MIN_VALUE) {
            System.out.println("No second largest element");
        } else {
            System.out.println("Largest = " + first + ", Second largest = " + second);
        }
    }
} // END OF PROGRAM