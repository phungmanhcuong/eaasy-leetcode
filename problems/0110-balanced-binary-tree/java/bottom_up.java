class Solution {
    public boolean isBalanced(TreeNode root) {
        return height(root) >= 0;
    }

    /** The height of the subtree, or -1 when it is not balanced. */
    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = height(node.left);
        if (left < 0) {
            return -1; // already known to be unbalanced: stop working
        }
        int right = height(node.right);
        if (right < 0 || Math.abs(left - right) > 1) {
            return -1;
        }
        return 1 + Math.max(left, right);
    }
}
