public class Main {
    public static void main(String[] args) {
        String s = " Java Programming Unit I ";
        String t = s.trim();
        System.out.println("trim : [" + t + "]");
        System.out.println("length : " + t.length());
        System.out.println("charAt(0) : " + t.charAt(0));
        System.out.println("indexOf(\"Pro\") : " + t.indexOf("Pro"));
        System.out.println("substring(5, 16) : " + t.substring(5, 16));
        System.out.println("toUpperCase : " + t.toUpperCase());
        System.out.println("replace : " + t.replace("Unit I", "Unit II"));
        System.out.println("contains(\"gram\") : " + t.contains("gram"));
        System.out.println("startsWith(\"Java\") : " + t.startsWith("Java"));
        String[] words = t.split(" ");
        String last = words[words.length - 1];
        System.out.println("split -> " + words.length + " words, last = " + last);
        System.out.println("join : " + String.join("-", words));
        System.out.println("valueOf(3.5) + 1 : " + String.valueOf(3.5) + 1);
        System.out.println("isEmpty : " + "".isEmpty());
    }
} // END OF PROGRAM