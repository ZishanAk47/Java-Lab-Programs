import java.io.*;

public class Main {
    static int fileReads = 0; // how many times the disk file is actually read

     static class CountingIn extends FileInputStream {
         CountingIn(String name) throws FileNotFoundException {
             super(name);
         }

          @Override
          public int read() throws IOException {
              fileReads++;
              return super.read();
          }

          @Override
          public int read(byte[] b, int off, int len) throws IOException {
              fileReads++;
              return super.read(b, off, len);
          }
     }

     static long copy(InputStream in, OutputStream out) throws IOException {
         long n = 0;
         int b;
         while ((b = in.read()) != -1) { // one byte at a time in both cases
             out.write(b);
             n++;
         }
         return n;
     }

    public static void main(String[] args) throws IOException {
        try (FileOutputStream f = new FileOutputStream("big.dat")) {
            f.write(new byte[100_000]);
        }
        try (InputStream in = new CountingIn("big.dat");
             OutputStream out = new FileOutputStream("copy1.dat")) {
            long n = copy(in, out);
            System.out.println("Unbuffered: copied " + n + " bytes with " + fileReads
                    + " file reads");
        }
        fileReads = 0;
        try (InputStream in = new BufferedInputStream(new CountingIn("big.dat"));
             OutputStream out = new BufferedOutputStream(new FileOutputStream("copy2.dat"))) {
            long n = copy(in, out);
            System.out.println("Buffered: copied " + n + " bytes with " + fileReads
                    + " file reads");
        }
        System.out.println("Both copies equal in size: "
                + (new File("copy1.dat").length() == new File("copy2.dat").length()));
    }
} // END OF PROGRAM