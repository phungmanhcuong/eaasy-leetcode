class Solution {
    public int findSecondMinimumValue(TreeNode root) {
        long best = smallestAbove(root, root.val);
        return best == Long.MAX_VALUE ? -1 : (int) best;
    }

    /** The smallest value in this subtree that is larger than min; Long.MAX_VALUE if there is none. */
    private long smallestAbove(TreeNode node, int min) {
        if (node == null) {
            return Long.MAX_VALUE;
        }
        if (node.val > min) {
            return node.val; // everything below is at least node.val: no need to look further
        }
        return Math.min(smallestAbove(node.left, min), smallestAbove(node.right, min));
    }
}
