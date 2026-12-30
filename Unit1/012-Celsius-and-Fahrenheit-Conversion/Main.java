public class Main {
    public static void main(String[] args) {
        // Temperature in Celsius.
        double celsius = 37.0;

          // c is double, so c * 9 is double and / 5 keeps decimals.
          double fahrenheit = celsius * 9 / 5 + 32;

          // Convert back to check the answer.
          double back = (fahrenheit - 32) * 5 / 9;

          System.out.println(celsius + " C = " + fahrenheit + " F");
          System.out.println(fahrenheit + " F = " + back + " C");
    }
} // END OF PROGRAM