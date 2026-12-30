public class Main {
    static boolean isPalindrome(String s, int left, int right) {
        if (left >= right) {
            return true; // base case: nothing left to compare
        }
        if (s.charAt(left) != s.charAt(right)) {
            return false;
        }
        return isPalindrome(s, left + 1, right - 1);
    }

    public static void main(String[] args) {
        String word = "madam";
        boolean result = isPalindrome(word, 0, word.length() - 1);
        System.out.println(word + (result ? " is a Palindrome" : " is not a Palindrome"));
    }
} // END OF PROGRAM