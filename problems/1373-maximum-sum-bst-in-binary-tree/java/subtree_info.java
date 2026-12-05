class Solution {
    private int best = 0; // the empty tree is a BST with sum 0

    public int maxSumBST(TreeNode root) {
        visit(root);
        return best;
    }

    /** {is BST (1/0), min, max, sum} of the subtree. */
    private int[] visit(TreeNode node) {
        if (node == null) {
            return new int[] {1, Integer.MAX_VALUE, Integer.MIN_VALUE, 0}; // empty: fits under any parent
        }
        int[] l = visit(node.left);
        int[] r = visit(node.right);
        if (l[0] == 1 && r[0] == 1 && l[2] < node.val && node.val < r[1]) {
            int sum = l[3] + r[3] + node.val;
            best = Math.max(best, sum);
            return new int[] {1, Math.min(l[1], node.val), Math.max(r[2], node.val), sum};
        }
        return new int[] {0, 0, 0, 0}; // not a BST, so no ancestor can be one either
    }
}
