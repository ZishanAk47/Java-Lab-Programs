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

     static Node reverse(Node h) {
         Node prev = null;
         while (h != null) {
             Node next = h.next;
             h.next = prev;
             prev = h;
             h = next;
         }
         return prev;
     }

     static boolean isPalindrome(Node head) {
         Node slow = head, fast = head;
         while (fast != null && fast.next != null) {
             slow = slow.next;
             fast = fast.next.next;
         }
         Node second = reverse(slow);
         for (Node a = head, b = second; b != null; a = a.next, b = b.next) {
             if (a.data != b.data) return false;
         }
         return true;
     }

    public static void main(String[] args) {
        System.out.println("1 2 3 2 1 -> " + isPalindrome(build(1, 2, 3, 2, 1)));
        System.out.println("1 2 2 1 -> " + isPalindrome(build(1, 2, 2, 1)));
        System.out.println("1 2 3 -> " + isPalindrome(build(1, 2, 3)));
    }
} // END OF PROGRAM