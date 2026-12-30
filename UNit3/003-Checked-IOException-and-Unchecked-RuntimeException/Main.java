import java.io.*;

public class Main {
    static void readFile(String name) throws IOException { // checked: must be declared
        try (BufferedReader br = new BufferedReader(new FileReader(name))) {
            System.out.println("First line: " + br.readLine());
        }
    }

    public static void main(String[] args) {
        try {
            readFile("marks_missing.txt");
        } catch (IOException e) { // checked exception handled
            System.out.println("Checked -> " + e.getClass().getSimpleName() + ": "
                    + e.getMessage());
        }
        try {
            int n = Integer.parseInt("abc"); // unchecked: compiler does not insist
            System.out.println(n);
        } catch (RuntimeException e) {
            System.out.println("Unchecked -> " + e.getClass().getSimpleName() + ": "
                    + e.getMessage());
        }
        System.out.println("Program continues normally after both errors.");
    }
} // END OF PROGRAM