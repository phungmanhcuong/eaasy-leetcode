class Solution {
    private int tilt = 0;

    public int findTilt(TreeNode root) {
        sum(root);
        return tilt;
    }

    /** Returns the sum of the subtree and adds this node's tilt to the total. */
    private int sum(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = sum(node.left);
        int right = sum(node.right);
        tilt += Math.abs(left - right);
        return left + right + node.val;
    }
}
