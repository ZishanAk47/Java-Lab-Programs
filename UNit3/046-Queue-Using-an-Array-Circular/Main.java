class Queue {
    private int[] arr;
    private int front = 0, count = 0;

     Queue(int capacity) {
         arr = new int[capacity];
     }

     void enqueue(int x) {
         if (count == arr.length) {
             System.out.println("Queue full: cannot add " + x);
             return;
         }
         arr[(front + count) % arr.length] = x;
         count++;
         System.out.println("Enqueued " + x);
     }

     int dequeue() {
         if (count == 0) {
             System.out.println("Queue empty");
             return -1;
         }
         int x = arr[front];
         front = (front + 1) % arr.length;
         count--;
         return x;
     }

     int peek() {
         return count == 0 ? -1 : arr[front];
     }
}

public class Main {
    public static void main(String[] args) {
        Queue q = new Queue(3);
        q.enqueue(1);
        q.enqueue(2);
        q.enqueue(3);
        q.enqueue(4); // full
        System.out.println("Dequeued " + q.dequeue());
        q.enqueue(4); // reuses the freed slot (circular)
        System.out.println("Front = " + q.peek());
        for (int i = 0; i < 4; i++) {
            System.out.println("Dequeued " + q.dequeue());
        }
    }
} // END OF PROGRAM