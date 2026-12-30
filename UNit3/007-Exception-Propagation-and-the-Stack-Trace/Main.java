public class Main {
    static void level3() {
        System.out.println("level3: throwing");
        throw new UnsupportedOperationException("not supported yet");
    }

     static void level2() {
         level3();
         System.out.println("level2: this line never runs");
     }

     static void level1() {
         try {
             level2();
         } catch (UnsupportedOperationException e) {
             System.out.println("level1 caught: " + e.getMessage());
             for (StackTraceElement s : e.getStackTrace()) {
                 System.out.println("at " + s.getMethodName());
             }
         }
     }

    public static void main(String[] args) {
        level1();
        System.out.println("main continues");
    }
} // END OF PROGRAM