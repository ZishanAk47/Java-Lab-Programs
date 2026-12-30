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

     static Node merge(Node a, Node b) {
         Node dummy = new Node(0), tail = dummy;
         while (a != null && b != null) {
             if (a.data <= b.data) {
                 tail.next = a;
                 a = a.next;
             } else {
                 tail.next = b;
                 b = b.next;
             }
             tail = tail.next;
         }
         tail.next = (a != null) ? a : b; // the remaining part
         return dummy.next;
     }

    public static void main(String[] args) {
        Node a = build(1, 4, 7, 10);
        Node b = build(2, 3, 8);
        print(merge(a, b));
    }
} // END OF PROGRAM