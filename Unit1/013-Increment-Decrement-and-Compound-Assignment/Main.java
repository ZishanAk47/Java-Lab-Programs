public class Main {
    public static void main(String[] args) {
        int x = 5;
        int a = ++x; // x becomes 6, then a = 6
        System.out.println("After a = ++x: a = " + a + ", x = " + x);

          int y = 5;
          int b = y++; // b = 5, then y becomes 6
          System.out.println("After b = y++: b = " + b + ", y = " + y);

          int z = 10;
          z += 5; // z = z + 5
          System.out.println("z += 5 -> " + z);
          z -= 3;
          System.out.println("z -= 3 -> " + z);
          z *= 2;
          System.out.println("z *= 2 -> " + z);
          z /= 4;
          System.out.println("z /= 4 -> " + z);
          z %= 4;
          System.out.println("z %= 4 -> " + z);
    }
} // END OF PROGRAM