public class Main {
    public static void main(String[] args) {
        // Simulated input; with a keyboard you would use Scanner and sc.nextInt().
        int[] input = {12, 7, 30, 21, -1, 99};
        int count = 0;
        int sum = 0;
        int i = 0;
        while (input[i] != -1) { // -1 is the sentinel (stop signal)
            sum += input[i];
            count++;
            i++;
        }
        if (count == 0) {
            System.out.println("No numbers entered");
        } else {
            double avg = (double) sum / count;
            System.out.printf("Count = %d, Sum = %d, Average = %.2f%n", count, sum, avg);
        }
    }
} // END OF PROGRAM