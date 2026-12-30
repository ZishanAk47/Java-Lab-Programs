import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        try (FileWriter w = new FileWriter("notes.txt")) {
            w.write("Java streams are easy\n");
        }
        try (FileWriter w = new FileWriter("notes.txt", true)) { // append mode
            w.write("Practice makes perfect\n");
        }
        int chars = 0, words = 0, lines = 0, c;
        boolean inWord = false;
        try (FileReader r = new FileReader("notes.txt")) {
            while ((c = r.read()) != -1) {
                chars++;
                if (c == '\n') lines++;
                if (Character.isWhitespace(c)) {
                    inWord = false;
                } else if (!inWord) {
                    inWord = true;
                    words++;
                }
            }
        }
        System.out.println("characters = " + chars + ", words = " + words + ", lines = "
                + lines);
    }
} // END OF PROGRAM