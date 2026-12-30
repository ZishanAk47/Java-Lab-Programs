public class Main {
    static void process(String s, int index) {
        int[] data = {10, 20, 30};
        try {
            int len = s.length(); // NullPointerException if s is null
            System.out.println("Value = "
                    + data[index] / (len - 3)); // AIOOBE or ArithmeticException
        } catch (ArithmeticException | ArrayIndexOutOfBoundsException e) { // multi-catch
            System.out.println("Calculation problem: " + e.getClass().getSimpleName());
        } catch (Exception e) { // anything else
            System.out.println("Other problem: " + e.getClass().getSimpleName());
        }
    }

    public static void main(String[] args) {
        process("hello", 0);
        process("abc", 1);
        process("hello", 3);
        process(null, 0);
    }
} // END OF PROGRAM