/**
 * CHALLENGE 3 — Reverse a linked list                          [medium]
 * (LeetCode #206)
 *
 * Given the head of a singly linked list (1 -> 2 -> 3 -> null), reverse it so
 * it becomes (3 -> 2 -> 1 -> null) and return the NEW head.
 *
 * The idea: walk the list once, flipping each node's .next to point backward.
 * Keep three references as you go:
 *   prev (starts null), curr (starts head), and a temp for curr.next.
 * On each step:
 *   next = curr.next;   curr.next = prev;   prev = curr;   curr = next;
 * When curr is null, prev is the new head.
 */
public class ReverseLinkedList {

    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    static ListNode reverse(ListNode head) {
        // TODO: reverse the pointers and return the new head
        return head;
    }

    // ---- helpers + test harness --------------------------------------------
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
        System.out.println(show(reverse(build(1, 2, 3))) + "   (expected: 3 -> 2 -> 1 -> null)");
        System.out.println(show(reverse(build(1)))       + "   (expected: 1 -> null)");
        System.out.println(show(reverse(build()))        + "   (expected: null)");
    }
}
