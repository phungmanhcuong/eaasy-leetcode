class Solution {
    private int best = 0;

    public int diameterOfBinaryTree(TreeNode root) {
        height(root);
        return best;
    }

    /** Number of nodes on the longest downward path starting at this node (0 for null). */
    private int height(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = height(node.left);
        int right = height(node.right);
        best = Math.max(best, left + right); // edges on the longest path that bends at this node
        return 1 + Math.max(left, right); // a path going up can use only one of the two arms
    }
}
