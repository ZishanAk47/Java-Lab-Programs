public class Main {
    public static void main(String[] args) {
        System.out.print("for: ");
        for (int i = 3; i <= 15; i += 3) {
            System.out.print(i + " ");
        }
        System.out.println();

           System.out.print("while: ");
           int j = 3;
           while (j <= 15) {
               System.out.print(j + " ");
               j += 3;
           }
           System.out.println();

           System.out.print("do-while: ");
           int k = 3;
           do {
                System.out.print(k + " ");
                k += 3;
           } while (k <= 15);
           System.out.println();

           int n = 100;
           do {
                System.out.println("do-while body ran once even though n = " + n + " > 15");
           } while (n <= 15);
    }
} // END OF PROGRAM