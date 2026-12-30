import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        try (PrintWriter pw = new PrintWriter(new FileWriter("poem.txt"))) {
            pw.println("Twinkle twinkle little star");
            pw.println("How I wonder what you are");
            pw.println("Up above the world so high");
        }
        int lines = 0;
        try (BufferedReader br = new BufferedReader(new FileReader("poem.txt"));
              BufferedWriter bw = new BufferedWriter(new FileWriter("poem_upper.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                 lines++;
                 bw.write(lines + ": " + line.toUpperCase());
                 bw.newLine();
            }
        }
        System.out.println(lines + " lines transformed. Contents of poem_upper.txt:");
        try (BufferedReader br = new BufferedReader(new FileReader("poem_upper.txt"))) {
            br.lines().forEach(System.out::println);
        }
    }
} // END OF PROGRAM