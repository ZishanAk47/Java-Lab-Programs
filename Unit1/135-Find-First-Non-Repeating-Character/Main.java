public class Main {
    public static void main(String[] args) {
        String s = "swiss";
        int[] freq = new int[256];
        for (char c : s.toCharArray()) {
            freq[c]++;
        }
        char answer = 0;
        for (char c : s.toCharArray()) {
            if (freq[c] == 1) {
                 answer = c;
                 break;
            }
        }
        if (answer == 0) {
            System.out.println("No non-repeating character");
        } else {
            System.out.println("First non-repeating character = " + answer);
        }
    }
} // END OF PROGRAM