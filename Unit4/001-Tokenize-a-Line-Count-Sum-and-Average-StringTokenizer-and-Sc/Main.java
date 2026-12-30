import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String line = in.hasNextLine() ? in.nextLine() : "12, 7 25 abc 6";
        System.out.println("Line: " + line);

          StringTokenizer st = new StringTokenizer(line, " ,"); // delimiters: space and comma
          int count = 0, sum = 0;
          while (st.hasMoreTokens()) {
              String tok = st.nextToken();
              try {
                  int n = Integer.parseInt(tok);
                  System.out.println("token " + tok + " -> integer " + n);
                  count++;
                  sum += n;
              } catch (NumberFormatException e) {
                  System.out.println("token " + tok + " -> not an integer, skipped");
              }
          }
          System.out.printf("StringTokenizer: count %d, sum %d, average %.2f%n", count, sum,
                  count == 0 ? 0.0 : (double) sum / count);

          Scanner sc = new Scanner(line).useDelimiter("[ ,]+");
          int c2 = 0, s2 = 0;
          while (sc.hasNext()) {
              if (sc.hasNextInt()) {
                  s2 += sc.nextInt();
                  c2++;
              } else {
                  sc.next(); // skip a word
              }
          }
          System.out.printf("Scanner: count %d, sum %d, average %.2f%n", c2, s2,
                  c2 == 0 ? 0.0 : (double) s2 / c2);
    }
} // END OF PROGRAM