public class Main {
    public static void main(String[] args) {
        String a = "Java"; // literal, stored in the string pool
        String b = "Java"; // same pooled object as a
        String c = new String("Java"); // a new object on the heap
        System.out.println("a == b : " + (a == b));
        System.out.println("a == c : " + (a == c));
        System.out.println("a.equals(c) : " + a.equals(c));
        System.out.println("a.equalsIgnoreCase(\"JAVA\") : " + a.equalsIgnoreCase("JAVA"));
        System.out.println("a.compareTo(\"Kotlin\") : " + a.compareTo("Kotlin"));

              char[] letters = {'O', 'O', 'P'};
              String fromChars = new String(letters);
              System.out.println("From char array: " + fromChars);
        }
} // END OF PROGRAM