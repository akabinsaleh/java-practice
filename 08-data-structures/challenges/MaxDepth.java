/**
 * CHALLENGE 4 — Maximum depth of a binary tree                  [medium]
 * (LeetCode #104)
 *
 * Return the number of nodes along the longest path from the root down to the
 * farthest leaf. An empty tree has depth 0; a single node has depth 1.
 *
 * Example:
 *        1
 *       / \
 *      2   3
 *     /
 *    4
 *   depth = 3  (1 -> 2 -> 4)
 *
 * This is a recursion classic. The depth of a node is:
 *   1 + max(depth of left subtree, depth of right subtree)
 * and the base case is: a null node has depth 0.
 */
public class MaxDepth {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    static int maxDepth(TreeNode root) {
        // TODO: base case for null, then 1 + max(left, right)
        return 0;
    }

    // ---- test harness -------------------------------------------------------
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        System.out.println(maxDepth(root)            + "   (expected: 3)");
        System.out.println(maxDepth(new TreeNode(1)) + "   (expected: 1)");
        System.out.println(maxDepth(null)            + "   (expected: 0)");
    }
}
