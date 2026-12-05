class Solution {
    private int moves;

    public int distributeCoins(TreeNode root) {
        moves = 0;
        excess(root);
        return moves;
    }

    /** Coins minus nodes in the subtree: what must leave it (positive) or enter it (negative). */
    private int excess(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = excess(node.left);
        int right = excess(node.right);
        moves += Math.abs(left) + Math.abs(right); // each unit of imbalance crosses the edge to this node once
        return node.val + left + right - 1;
    }
}
