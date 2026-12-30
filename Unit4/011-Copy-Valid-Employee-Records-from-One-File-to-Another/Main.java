import java.io.*;

public class Main {
    public static void main(String[] args) {
        String[] data = {"id,name,salary", "1,Asha,52000", "2,Ravi,abc", "3,,40000",
                "4,Meera,61000", "5,John"};
        int valid = 0, invalid = 0;
        try {
            try (PrintWriter pw = new PrintWriter(new FileWriter("employees.txt"))) {
                for (String d : data) pw.println(d);
            }
            try (BufferedReader br = new BufferedReader(new FileReader("employees.txt"));
                  BufferedWriter bw = new BufferedWriter(new FileWriter("valid.txt"))) {
                br.readLine(); // skip header
                String line;
                while ((line = br.readLine()) != null) {
                     String[] f = line.split(",");
                     boolean ok = f.length == 3 && !f[1].isBlank() && f[0].matches("\\d+")
                              && f[2].matches("\\d+(\\.\\d+)?");
                     if (ok) {
                         bw.write(line);
                         bw.newLine();
                         valid++;
                     } else {
                         System.out.println("Rejected: " + line);
                         invalid++;
                     }
                }
            }
            System.out.println("Valid " + valid + ", invalid " + invalid
                     + ". valid.txt contains:");
            try (BufferedReader br = new BufferedReader(new FileReader("valid.txt"))) {
                String l;
                while ((l = br.readLine()) != null) System.out.println("-> " + l);
            }
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
    }
} // END OF PROGRAM