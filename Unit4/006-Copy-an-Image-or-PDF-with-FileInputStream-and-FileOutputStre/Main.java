import java.io.*;

public class Main {
    public static void main(String[] args) throws IOException {
        String pdf = "%PDF-1.4\n1 0 obj << /Type /Catalog >> endobj\n"
                + "trailer << /Root 1 0 R >>\n%%EOF\n";
        try (FileOutputStream make = new FileOutputStream("sample.pdf")) {
            make.write(pdf.getBytes("US-ASCII"));
        }

           String src = "sample.pdf", dst = "copy_of_sample.pdf";
           long total = 0;
           try (FileInputStream in = new FileInputStream(src);
                 FileOutputStream out = new FileOutputStream(dst)) {
               byte[] buf = new byte[16]; // small buffer, so several reads are needed
               int n, reads = 0;
               while ((n = in.read(buf)) != -1) {
                    out.write(buf, 0, n);
                    total += n;
                    reads++;
               }
               System.out.println("read() calls: " + reads);
           } catch (FileNotFoundException e) {
               System.out.println("Source file not found: " + src);
               return;
           }
           System.out.println("Bytes copied: " + total);
           System.out.println("Sizes match: "
                    + (new File(src).length() == new File(dst).length()));
    }
} // END OF PROGRAM