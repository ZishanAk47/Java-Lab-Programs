public class Main {
    public static void main(String[] args) {
        char ch = 'E';
        // Make the check case-insensitive.
        char lower = Character.toLowerCase(ch);
        if (lower == 'a' || lower == 'e' || lower == 'i' || lower == 'o' || lower == 'u') {
            System.out.println(ch + " is a Vowel");
        } else if (lower >= 'a' && lower <= 'z') {
            System.out.println(ch + " is a Consonant");
        } else {
            System.out.println(ch + " is not an alphabet letter");
        }
    }
} // END OF PROGRAM