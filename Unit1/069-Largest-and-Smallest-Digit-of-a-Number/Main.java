public class Main {
    public static void main(String[] args) {
        int n = 528193;
        int temp = n;
        int largest = 0, smallest = 9;
        do {
             int d = temp % 10;
             if (d > largest) largest = d;
             if (d < smallest) smallest = d;
             temp /= 10;
        } while (temp > 0);
        System.out.println("Largest digit = " + largest + ", Smallest digit = " + smallest);
    }
} // END OF PROGRAM