public class Main {
    public static void main(String[] args) {
        int hour = 3;
        int minute = 30;
        double minuteAngle = 6 * minute; // 360 / 60
        double hourAngle = 30 * (hour % 12) + 0.5 * minute; // 360 / 12, plus drift
        double diff = Math.abs(hourAngle - minuteAngle);
        double angle = Math.min(diff, 360 - diff);
        System.out.printf("Angle at %d:%02d = %.1f degrees%n", hour, minute, angle);
    }
} // END OF PROGRAM