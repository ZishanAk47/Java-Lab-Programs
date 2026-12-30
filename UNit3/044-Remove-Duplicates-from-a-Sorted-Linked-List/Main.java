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

     static void removeDuplicates(Node head) {
         Node t = head;
         while (t != null && t.next != null) {
             if (t.data == t.next.data) t.next = t.next.next;
             else t = t.next;
         }
     }

    public static void main(String[] args) {
        Node head = build(1, 1, 2, 3, 3, 3, 4);
        print(head);
        removeDuplicates(head);
        print(head);
    }
} // END OF PROGRAM