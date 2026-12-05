class Solution {
    private int best = Integer.MAX_VALUE;
    private Integer prev = null; // value of the node visited just before, in sorted order

    public int minDiffInBST(TreeNode root) {
        inorder(root);
        return best;
    }

    private void inorder(TreeNode node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        if (prev != null) {
            best = Math.min(best, node.val - prev); // neighbours in sorted order
        }
        prev = node.val;
        inorder(node.right);
    }
}
