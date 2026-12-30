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

     static Node delete(Node head, int key) {
         if (head == null) return null;
         if (head.data == key) return head.next;
         Node t = head;
         while (t.next != null && t.next.data != key) t = t.next;
         if (t.next == null) System.out.println(key + " not found");
         else t.next = t.next.next; // bypass the node
         return head;
     }

    public static void main(String[] args) {
        Node head = build(5, 10, 15, 20);
        print(head);
        head = delete(head, 15);
        print(head);
        head = delete(head, 5);
        print(head);
        head = delete(head, 99);
    }
} // END OF PROGRAM