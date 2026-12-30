import java.io.*;

public class Main {
    static void describe(File f) {
        System.out.println("Path: " + f.getName());
        if (!f.exists()) {
            System.out.println(" does not exist (invalid or missing path)");
            return;
        }
        System.out.println(" exists: true, readable: " + f.canRead() + ", writable: "
                + f.canWrite());
        System.out.println(" file: " + f.isFile() + ", directory: " + f.isDirectory());
        if (f.isFile()) System.out.println(" length: " + f.length() + " bytes"); // files only
    }

    public static void main(String[] args) throws IOException {
        try (FileWriter w = new FileWriter("report.txt")) {
            w.write("Java file handling demo\n");
        }
        File dir = new File("data_dir");
        dir.mkdir();
        describe(new File("report.txt"));
        describe(dir);
        describe(new File("no_such_folder/marks.txt"));
    }
} // END OF PROGRAM