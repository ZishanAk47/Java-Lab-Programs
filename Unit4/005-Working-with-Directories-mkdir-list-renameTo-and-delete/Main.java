import java.io.*;
import java.util.*;

public class Main {
    static void show(File dir) {
        String[] names = dir.list();
        Arrays.sort(names);
        System.out.println(dir.getName() + " contains " + Arrays.toString(names));
    }

    public static void main(String[] args) throws IOException {
        File dir = new File("lab_files");
        System.out.println("mkdirs: " + dir.mkdirs() + ", is directory: "
                + dir.isDirectory());
        for (String n : new String[] {"a.txt", "b.txt", "c.txt"}) {
            System.out.println("create " + n + ": " + new File(dir, n).createNewFile());
        }
        System.out.println("create a.txt again: " + new File(dir, "a.txt").createNewFile());
        show(dir);
        new File(dir, "b.txt").renameTo(new File(dir, "b_renamed.txt"));
        show(dir);
        for (File f : dir.listFiles()) f.delete();
        System.out.println("folder deleted: " + dir.delete() + ", exists now: "
                + dir.exists());
    }
} // END OF PROGRAM