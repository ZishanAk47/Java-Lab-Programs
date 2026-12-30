import java.io.*;

public class Main {
    static String chain(Class<?> c) {
        StringBuilder sb = new StringBuilder(c.getSimpleName());
        while (c != Throwable.class) {
            c = c.getSuperclass();
            sb.append(" -> ").append(c.getSimpleName());
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        Class<?>[] all = {ArithmeticException.class, NullPointerException.class,
                NumberFormatException.class,
            IOException.class, FileNotFoundException.class, InterruptedException.class,
                    OutOfMemoryError.class};
        for (Class<?> c : all) {
            boolean unchecked = RuntimeException.class.isAssignableFrom(c)
                    || Error.class.isAssignableFrom(c);
            System.out.println((unchecked ? "[unchecked] " : "[checked] ") + chain(c));
        }
    }
} // END OF PROGRAM