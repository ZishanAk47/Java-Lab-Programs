class Node {
    int data;
    Node next;

     Node(int data) {
         this.data = data;
     }
}

public class Main {
    public static void main(String[] args) {
        Node head = new Node(10);
        head.next = new Node(20);
        head.next.next = new Node(30);
        int count = 0, sum = 0;
        for (Node t = head; t != null; t = t.next) { // traversal
            System.out.print(t.data + " -> ");
            count++;
            sum += t.data;
        }
        System.out.println("null");
        System.out.println("Nodes = " + count + ", Sum = " + sum);
    }
} // END OF PROGRAM