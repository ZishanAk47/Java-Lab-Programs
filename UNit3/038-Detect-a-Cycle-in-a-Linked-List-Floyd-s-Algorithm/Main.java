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

     static boolean hasCycle(Node head) {
         Node slow = head, fast = head;
         while (fast != null && fast.next != null) {
             slow = slow.next;
             fast = fast.next.next;
             if (slow == fast) return true; // same node object
         }
         return false;
     }

    public static void main(String[] args) {
        Node head = build(1, 2, 3, 4, 5);
        System.out.println("Cycle before linking? " + hasCycle(head));
        Node last = head;
        while (last.next != null) last = last.next;
        last.next = head.next; // 5 -> 2 creates a cycle
        System.out.println("Cycle after linking 5 -> 2? " + hasCycle(head));
    }
} // END OF PROGRAM