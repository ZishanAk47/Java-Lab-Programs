public class Main {
    static int countVowels(String s) {
        if (s.isEmpty()) {
            return 0;
        }
        char c = Character.toLowerCase(s.charAt(0));
        int first = ("aeiou".indexOf(c) >= 0) ? 1 : 0;
        return first + countVowels(s.substring(1));
    }

    public static void main(String[] args) {
        String text = "Java Programming";
        System.out.println("Vowels in \"" + text + "\" = " + countVowels(text));
    }
} // END OF PROGRAM