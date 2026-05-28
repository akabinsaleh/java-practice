/**
 * SOLUTION — Maximum depth of a binary tree
 *
 * Recursion mirrors the tree's own shape. The depth of a node is one (for
 * itself) plus the deeper of its two subtrees. The base case — a null node has
 * depth 0 — is what stops the recursion at the leaves' children.
 */
public class MaxDepth {

    static class TreeNode {
        int val;
        TreeNode left, right;
        TreeNode(int val) { this.val = val; }
    }

    static int maxDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        return 1 + Math.max(maxDepth(root.left), maxDepth(root.right));
    }

    public static void main(String[] args) {
        TreeNode root = new TreeNode(1);
        root.left = new TreeNode(2);
        root.right = new TreeNode(3);
        root.left.left = new TreeNode(4);
        System.out.println(maxDepth(root));
        System.out.println(maxDepth(new TreeNode(1)));
        System.out.println(maxDepth(null));
    }
}
