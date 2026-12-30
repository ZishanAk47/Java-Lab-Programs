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

     static Node intersection(Node h1, Node h2) {
         Node a = h1, b = h2;
         while (a != b) {
             a = (a == null) ? h2 : a.next;
             b = (b == null) ? h1 : b.next;
         }
         return a;
     }

    public static void main(String[] args) {
        Node common = build(8, 9, 10);
        Node l1 = build(1, 2, 3);
        l1.next.next.next = common; // 1 2 3 8 9 10
        Node l2 = build(7);
        l2.next = common; // 7 8 9 10
        Node x = intersection(l1, l2);
        System.out.println("Lists meet at node " + (x == null ? "none" : x.data));
        System.out.println("Separate lists meet? " + intersection(build(1, 2), build(3, 4)));
    }
} // END OF PROGRAM