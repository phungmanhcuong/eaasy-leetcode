class Solution {
    private final Map<TreeNode, Integer> depth = new HashMap<>();
    private int maxDepth = 0;

    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        measure(root, 0);
        return lca(root);
    }

    private void measure(TreeNode node, int d) {
        if (node == null) {
            return;
        }
        depth.put(node, d);
        maxDepth = Math.max(maxDepth, d);
        measure(node.left, d + 1);
        measure(node.right, d + 1);
    }

    /** Lowest common ancestor of the deepest nodes inside this subtree, or null if it has none. */
    private TreeNode lca(TreeNode node) {
        if (node == null || depth.get(node) == maxDepth) {
            return node;
        }
        TreeNode left = lca(node.left);
        TreeNode right = lca(node.right);
        if (left != null && right != null) {
            return node; // deepest nodes in both subtrees
        }
        return left != null ? left : right;
    }
}
