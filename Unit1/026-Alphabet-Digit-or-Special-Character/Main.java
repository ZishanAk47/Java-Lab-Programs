public class Main {
    public static void main(String[] args) {
        char ch = '#';
        if (Character.isLetter(ch)) {
            System.out.println(ch + " is an Alphabet");
        } else if (Character.isDigit(ch)) {
            System.out.println(ch + " is a Digit");
        } else {
            System.out.println(ch + " is a Special character");
        }
    }
} // END OF PROGRAM