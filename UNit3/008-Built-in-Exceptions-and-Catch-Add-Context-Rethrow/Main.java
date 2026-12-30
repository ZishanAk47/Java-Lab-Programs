public class Main {
    static int loadMarks(String text, int line) {
        try {
            return Integer.parseInt(text);
        } catch (NumberFormatException e) {
            // add context and rethrow; e is kept as the cause
            throw new IllegalStateException("Bad marks on line " + line + " of marks.csv", e);
        }
    }

    public static void main(String[] args) {
        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            System.out.println("1. ArithmeticException: " + e.getMessage());
        }
        try {
            int n = Integer.parseInt("12a");
        } catch (NumberFormatException e) {
            System.out.println("2. NumberFormatException: " + e.getMessage());
        }
        try {
            int[] a = new int[3];
            a[3] = 7;
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("3. ArrayIndexOutOfBoundsException: " + e.getMessage());
        }
        try {
            System.out.println("Marks: " + loadMarks("95", 1));
            System.out.println("Marks: " + loadMarks("9S", 2));
        } catch (IllegalStateException e) {
            System.out.println("Rethrown: " + e.getMessage());
            System.out.println("Original cause: " + e.getCause());
        }
    }
} // END OF PROGRAM