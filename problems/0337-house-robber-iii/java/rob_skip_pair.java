class Solution {
    public int rob(TreeNode root) {
        int[] res = best(root);
        return Math.max(res[0], res[1]);
    }

    /** Returns {best total in this subtree with the node robbed, best total with the node skipped}. */
    private int[] best(TreeNode node) {
        if (node == null) {
            return new int[] {0, 0};
        }
        int[] left = best(node.left);
        int[] right = best(node.right);
        int robbed = node.val + left[1] + right[1]; // the children must then be skipped
        int skipped = Math.max(left[0], left[1]) + Math.max(right[0], right[1]); // each child is free to choose
        return new int[] {robbed, skipped};
    }
}
