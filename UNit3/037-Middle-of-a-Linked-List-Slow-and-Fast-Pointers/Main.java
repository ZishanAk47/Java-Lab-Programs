class Node {
    int data;
    Node next;

     Node(int data) {
         this.data = data;
     }
}

public class Main {
    static Node build(int... v) {
        Node head = null, tail = null;
        for (int x : v) {
            Node n = new Node(x);
            if (head == null) head = n;
            else tail.next = n;
            tail = n;
        }
        return head;
    }

     static int middle(Node head) {
         Node slow = head, fast = head;
         while (fast != null && fast.next != null) {
             slow = slow.next;
             fast = fast.next.next;
         }
         return slow.data;
     }

    public static void main(String[] args) {
        System.out.println("Middle of 1..5 = " + middle(build(1, 2, 3, 4, 5)));
        System.out.println("Middle of 1..6 = " + middle(build(1, 2, 3, 4, 5, 6)));
    }
} // END OF PROGRAM