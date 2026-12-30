public class Main {
    public static void main(String[] args) {
        String s = "Madam";
        String t = s.toLowerCase();
        boolean pal = true;
        for (int i = 0, j = t.length() - 1; i < j; i++, j--) {
            if (t.charAt(i) != t.charAt(j)) {
                pal = false;
                break;
            }
        }
        System.out.println(s + (pal ? " is a Palindrome" : " is not a Palindrome"));
    }
} // END OF PROGRAM