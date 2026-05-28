import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Runnable demo of the core interview data structures: HashSet, HashMap,
 * a stack and a queue (both via ArrayDeque), a linked list, and a binary tree.
 *
 * Run:
 *   javac Example.java
 *   java Example
 */
public class Example {

    // A linked-list node.
    static class ListNode {
        int val;
        ListNode next;
        ListNode(int val) { this.val = val; }
    }

    // A binary-tree node.
    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    // Depth-first size of a tree, via recursion.
    static int countNodes(TreeNode node) {
        if (node == null) return 0;
        return 1 + countNodes(node.left) + countNodes(node.right);
    }

    public static void main(String[] args) {
        // HashSet: O(1) membership
        Set<Integer> seen = new HashSet<>(Set.of(1, 2, 3));
        System.out.println("seen contains 2? " + seen.contains(2));
        System.out.println("seen contains 9? " + seen.contains(9));

        // HashMap: O(1) key -> value
        Map<String, Integer> ages = new HashMap<>();
        ages.put("ana", 30);
        System.out.println("ana's age = " + ages.get("ana"));

        // Stack (LIFO) via ArrayDeque
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(1); stack.push(2); stack.push(3);
        System.out.println("stack pop = " + stack.pop() + " (expected 3, last in)");

        // Queue (FIFO) via ArrayDeque
        Deque<Integer> queue = new ArrayDeque<>();
        queue.offer(1); queue.offer(2); queue.offer(3);
        System.out.println("queue poll = " + queue.poll() + " (expected 1, first in)");

        // Linked list: 1 -> 2 -> 3, then walk it
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(3);
        StringBuilder chain = new StringBuilder();
        for (ListNode n = head; n != null; n = n.next) chain.append(n.val).append(" -> ");
        System.out.println("list: " + chain + "null");

        // Binary tree: count nodes by recursion
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        System.out.println("tree node count = " + countNodes(root) + " (expected 4)");
    }
}
