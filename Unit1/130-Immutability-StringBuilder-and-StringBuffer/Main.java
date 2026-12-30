public class Main {
    public static void main(String[] args) {
        String s = "Hello";
        s.concat(" World"); // result is thrown away; s is unchanged
        System.out.println("After concat without assignment: " + s);
        s = s.concat(" World"); // assign the new object
        System.out.println("After assignment: " + s);

             StringBuilder sb = new StringBuilder("Java");
             sb.append(" is").append(" fun");
             sb.insert(0, ">> ");
             System.out.println("StringBuilder: " + sb);
             sb.reverse();
             System.out.println("Reversed: " + sb);
             sb.reverse().setCharAt(3, 'j');
             System.out.println("setCharAt: " + sb + ", length = " + sb.length());

             StringBuffer buf = new StringBuffer();
             for (int i = 1; i <= 5; i++) {
                 buf.append(i).append(i < 5 ? "," : "");
             }
             System.out.println("StringBuffer: " + buf);
     }
} // END OF PROGRAM