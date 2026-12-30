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

    static Node reverse(Node head) {
        Node prev = null, cur = head;
        while (cur != null) {
            Node next = cur.next; // remember the rest
            cur.next = prev; // reverse the link
            prev = cur;
            cur = next;
        }
        return prev;
    }

    public static void main(String[] args) {
        Node head = build(1, 2, 3, 4, 5);
        print(head);
        head = reverse(head);
        print(head);
    }
} // END OF PROGRAM