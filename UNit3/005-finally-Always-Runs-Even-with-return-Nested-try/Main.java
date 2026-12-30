public class Main {
    static String test(int k) {
        try {
            if (k == 1) throw new IllegalStateException("problem in case 1");
            if (k == 2) return "returned from try";
            return "normal end";
        } catch (IllegalStateException e) {
            return "caught: " + e.getMessage();
        } finally {
            System.out.println("finally runs for case " + k);
        }
    }

    public static void main(String[] args) {
        for (int k = 0; k <= 2; k++) System.out.println(" -> " + test(k));
        try { // outer try
            try { // inner try has no catch for this exception
                Object o = "text";
                Integer i = (Integer) o;
            } finally {
                System.out.println("inner finally");
            }
        } catch (ClassCastException e) {
            System.out.println("outer catch: ClassCastException");
        }
    }
} // END OF PROGRAM