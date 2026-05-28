/**
 * SOLUTION — Reverse a linked list
 *
 * Three pointers march down the list. At each node we "remember" the rest
 * (next), flip the current node to point at prev, then slide prev and curr
 * forward. When curr runs off the end, prev is sitting on the old last node,
 * which is the new head. O(n) time, O(1) extra space.
 */
public class ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    static ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;
        while (curr != null) {
            ListNode next = curr.next;  // remember the rest of the list
            curr.next = prev;           // flip this node's pointer backward
            prev = curr;                // advance prev
            curr = next;                // advance curr
        }
        return prev;
    }

    static ListNode build(int... vals) {
        ListNode dummy = new ListNode(0), tail = dummy;
        for (int v : vals) { tail.next = new ListNode(v); tail = tail.next; }
        return dummy.next;
    }

    static String show(ListNode head) {
        StringBuilder sb = new StringBuilder();
        for (ListNode n = head; n != null; n = n.next) sb.append(n.val).append(" -> ");
        return sb.append("null").toString();
    }

    public static void main(String[] args) {
        System.out.println(show(reverse(build(1, 2, 3))));
        System.out.println(show(reverse(build(1))));
        System.out.println(show(reverse(build())));
    }
}
