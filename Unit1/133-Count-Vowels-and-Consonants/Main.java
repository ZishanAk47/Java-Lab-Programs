public class Main {
    public static void main(String[] args) {
        String s = "Object Oriented Programming";
        int vowels = 0, consonants = 0;
        for (char c : s.toLowerCase().toCharArray()) {
            if (c >= 'a' && c <= 'z') {
                if ("aeiou".indexOf(c) >= 0) {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }
        System.out.println("Vowels = " + vowels + ", Consonants = " + consonants);
    }
} // END OF PROGRAM