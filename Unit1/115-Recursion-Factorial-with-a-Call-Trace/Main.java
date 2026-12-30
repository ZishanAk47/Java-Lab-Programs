public class Main {
    static long fact(int n, String indent) {
        System.out.println(indent + "fact(" + n + ") called");
        if (n <= 1) {
            System.out.println(indent + "fact(" + n + ") returns 1");
            return 1; // base case
        }
        long result = n * fact(n - 1, indent + "..");
        System.out.println(indent + "fact(" + n + ") returns " + result);
        return result;
    }

    public static void main(String[] args) {
        int n = 4;
        System.out.println(n + "! = " + fact(n, ""));
    }
} // END OF PROGRAM