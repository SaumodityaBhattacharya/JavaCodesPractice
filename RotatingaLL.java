import java.util.Scanner;
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }

    public static void printList(Node head) {
        Node curr = head;
        while (curr != null) {
            System.out.print(curr.data + " -> ");
            curr = curr.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

       
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        Node head = null, tail = null;

        System.out.println("Enter " + n + " elements:");
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            Node newNode = new Node(val);
            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        // 3. Read rotation count k
        System.out.print("Enter k (positions to rotate): ");
        int k = sc.nextInt();

        System.out.print("Original List: ");
        printList(head);

        // 4. Call your rotate method
        Solution sol = new Solution();
        head = sol.rotate(head, k);

        // 5. Print the rotated linked list
        System.out.print("Rotated List:  ");
        printList(head);

        sc.close();
    }
}

class Solution {
    public Node rotate(Node head, int k) {
        if (head == null || head.next == null || k == 0) return head;

        Node curr = head;
        int l = 1; // find length of ll
        while (curr.next != null) {
            curr = curr.next;
            l++;
        }

        k = k % l;
        if (k == 0) return head; // checking remainder

        curr.next = head; // make it circular

        for (int i = 0; i < k; i++) {
            curr = curr.next; // reaching the new tail k steps forward
        }

        Node newHead = curr.next;
        curr.next = null;

        return newHead;
    }
}
