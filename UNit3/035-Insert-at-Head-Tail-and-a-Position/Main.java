class Node {
    int data;
    Node next;

     Node(int data) {
         this.data = data;
     }
}

public class Main {
    static Node insertHead(Node head, int x) {
        Node n = new Node(x);
        n.next = head;
        return n;
    }

     static Node insertTail(Node head, int x) {
         Node n = new Node(x);
         if (head == null) return n;
         Node t = head;
         while (t.next != null) t = t.next;
         t.next = n;
         return head;
     }

     static Node insertAt(Node head, int pos, int x) {
         if (pos == 0) return insertHead(head, x);
         Node t = head;
         for (int i = 0; i < pos - 1 && t != null; i++) t = t.next;
         if (t == null) {
             System.out.println("Position " + pos + " is out of range");
             return head;
         }
         Node n = new Node(x);
         n.next = t.next;
         t.next = n;
         return head;
     }

     static void print(Node head) {
         for (Node t = head; t != null; t = t.next) {
             System.out.print(t.data + " -> ");
         }
         System.out.println("null");
     }

     public static void main(String[] args) {
         Node head = null;
         head = insertTail(head, 20);
         head = insertTail(head, 40);
         print(head);
         head = insertHead(head, 10);
         print(head);
         head = insertAt(head, 2, 30);
         print(head);
         head = insertAt(head, 9, 99);
     }









 } // END OF PROGRAM