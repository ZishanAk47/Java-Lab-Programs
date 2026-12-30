public class Main {
    static void validate(String name, int marks, int age) throws Exception {
        if (age < 0) {
            throw new Exception("age cannot be negative: " + age);
        }
        if (marks < 0 || marks > 100) {
            throw new IllegalArgumentException("marks must be 0-100, got " + marks);
        }
        System.out.println(name + ": valid (marks " + marks + ", age " + age + ")");
    }

    public static void main(String[] args) {
        String[] names = {"Asha", "Ravi", "John"};
        int[] marks = {88, 120, 70};
        int[] ages = {19, 20, -3};
        for (int i = 0; i < names.length; i++) {
            try {
                validate(names[i], marks[i], ages[i]);
            } catch (IllegalArgumentException e) { // specific type first
                System.out.println(names[i] + ": invalid marks -> " + e.getMessage());
            } catch (Exception e) { // general type last
                System.out.println(names[i] + ": invalid data -> " + e.getMessage());
            } finally {
                System.out.println("finally: record " + (i + 1) + " checked");
            }
        }
    }
} // END OF PROGRAM