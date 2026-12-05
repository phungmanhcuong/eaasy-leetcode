class Solution {
    private int best = 0;

    public int longestUnivaluePath(TreeNode root) {
        arm(root);
        return best;
    }

    /** Longest path (in edges) that starts at node, goes down, and keeps node's value. */
    private int arm(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = arm(node.left); // computed for both children first: every node must be visited
        int right = arm(node.right);
        int leftArm = node.left != null && node.left.val == node.val ? left + 1 : 0;
        int rightArm = node.right != null && node.right.val == node.val ? right + 1 : 0;
        best = Math.max(best, leftArm + rightArm); // the path that bends at this node
        return Math.max(leftArm, rightArm); // the parent can continue only one of the arms
    }
}
