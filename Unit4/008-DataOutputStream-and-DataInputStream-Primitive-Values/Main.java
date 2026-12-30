import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        try (var out = new DataOutputStream(new FileOutputStream("values.bin"))) {
            out.writeInt(2026);
            out.writeDouble(9.75);
            out.writeBoolean(true);
            out.writeChar('J');
            out.writeUTF("Java");
        }
        System.out.println("File size: " + new File("values.bin").length() + " bytes");
        try (DataInputStream in = new DataInputStream(new FileInputStream("values.bin"))) {
            int year = in.readInt(); // same order as written
            double cgpa = in.readDouble();
            boolean passed = in.readBoolean();
            char grade = in.readChar();
            String course = in.readUTF();
            System.out.println("int " + year + ", double " + cgpa + ", boolean " + passed
                    + ", char " + grade + ", String " + course);
        }
    }
} // END OF PROGRAM