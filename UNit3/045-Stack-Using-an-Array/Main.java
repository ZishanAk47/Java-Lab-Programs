class Stack {
    private int[] arr;
    private int top = -1;

     Stack(int size) {
         arr = new int[size];
     }

     void push(int x) {
         if (top == arr.length - 1) {
             System.out.println("Overflow: cannot push " + x);
             return;
         }
         arr[++top] = x;
         System.out.println("Pushed " + x);
     }

     int pop() {
         if (top == -1) {
             System.out.println("Underflow: stack is empty");
             return -1;
         }
         return arr[top--];
     }

     int peek() {
         return top == -1 ? -1 : arr[top];
     }

     boolean isEmpty() {
         return top == -1;
     }
}

public class Main {
    public static void main(String[] args) {
        Stack s = new Stack(3);
        s.push(10);
        s.push(20);
        s.push(30);
        s.push(40); // overflow
        System.out.println("Peek = " + s.peek());
        while (!s.isEmpty()) {
            System.out.println("Popped " + s.pop());
        }
        s.pop(); // underflow
    }
} // END OF PROGRAM