import java.util.*;

public class Main {
    public static void main(String[] args) {
        String typed = "21\nAsha Begum\n8.75 CSE\nabc 42\n";
        Scanner sc = new Scanner(typed);
        int age = sc.nextInt();
        String rest = sc.nextLine(); // only the line break after 21
        System.out.println("age = " + age + ", nextLine() right after gave \"" + rest + "\"");
        String name = sc.nextLine(); // now the real line
        double cgpa = sc.nextDouble();
        String branch = sc.next();
        System.out.println("name = " + name + ", cgpa = " + cgpa + ", branch = " + branch);
        System.out.println("next token is int? " + sc.hasNextInt());
        System.out.println("skipped word: " + sc.next() + ", then int: " + sc.nextInt());
        System.out.println("more input? " + sc.hasNext());
        sc.close();
    }
} // END OF PROGRAM