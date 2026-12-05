class Solution {
    public int pathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return 0;
        }
        // paths that start at the root, plus paths that lie entirely in a subtree
        return startingAt(root, targetSum) + pathSum(root.left, targetSum) + pathSum(root.right, targetSum);
    }

    /** Downward paths that start exactly at this node and sum to `remaining`. */
    private int startingAt(TreeNode node, long remaining) {
        if (node == null) {
            return 0;
        }
        remaining -= node.val;
        return (remaining == 0 ? 1 : 0) + startingAt(node.left, remaining) + startingAt(node.right, remaining);
    }
}
