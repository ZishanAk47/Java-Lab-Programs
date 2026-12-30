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
    static void print(Node head) {
        for (Node t = head; t != null; t = t.next) {
            System.out.print(t.data + " -> ");
        }
        System.out.println("null");
    }

     static Node removeNthFromEnd(Node head, int n) {
         Node dummy = new Node(0);
         dummy.next = head;
         Node fast = dummy, slow = dummy;
         for (int i = 0; i < n; i++) fast = fast.next;
         while (fast.next != null) {
             fast = fast.next;
             slow = slow.next;
         }
         slow.next = slow.next.next;
         return dummy.next;
     }

    public static void main(String[] args) {
        Node head = build(10, 20, 30, 40, 50);
        print(head);
        head = removeNthFromEnd(head, 2);
        print(head);
        head = removeNthFromEnd(head, 4); // removes the head
        print(head);
    }
} // END OF PROGRAM