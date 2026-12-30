public class Main {
    public static void main(String[] args) {
        String a = "listen";
        String b = "silent";
        boolean anagram = a.length() == b.length();
        int[] count = new int[26];
        for (int i = 0; anagram && i < a.length(); i++) {
            count[a.charAt(i) - 'a']++;
            count[b.charAt(i) - 'a']--;
        }
        for (int c : count) {
            if (c != 0) {
                anagram = false;
            }
        }
        String verdict = anagram ? " are anagrams" : " are not anagrams";
        System.out.println(a + " and " + b + verdict);
    }
} // END OF PROGRAM