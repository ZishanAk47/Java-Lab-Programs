public class Main {
    public static void main(String[] args) {
        double a = 20;
        double b = 8;
        char op = '*';
        switch (op) {
            case '+': System.out.println(a + " + " + b + " = " + (a + b)); break;
            case '-': System.out.println(a + " - " + b + " = " + (a - b)); break;
            case '*': System.out.println(a + " * " + b + " = " + (a * b)); break;
            case '/':
                if (b == 0) {
                    System.out.println("Error: division by zero");
                } else {
                    System.out.println(a + " / " + b + " = " + (a / b));
                }
                break;
            case '%': System.out.println(a + " % " + b + " = " + (a % b)); break;
            default: System.out.println("Unknown operator " + op);
        }
    }
} // END OF PROGRAM