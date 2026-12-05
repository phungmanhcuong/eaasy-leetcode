class Solution {
    private int count;

    public int countDominantNodes(TreeNode root) {
        count = 0;
        maxOf(root);
        return count;
    }

    private long maxOf(TreeNode node) { // largest value in the subtree; the tree is complete, so depth is small
        if (node == null) {
            return Long.MIN_VALUE;
        }
        long below = Math.max(maxOf(node.left), maxOf(node.right));
        if (node.val >= below) {
            count++; // its own value is the largest
        }
        return Math.max(below, node.val);
    }
}
