class Solution {
    private int matches = 0;

    public int averageOfSubtree(TreeNode root) {
        walk(root);
        return matches;
    }

    /** Returns {sum, count} of the subtree. */
    private int[] walk(TreeNode node) {
        if (node == null) {
            return new int[] {0, 0};
        }
        int[] l = walk(node.left);
        int[] r = walk(node.right);
        int sum = l[0] + r[0] + node.val;
        int count = l[1] + r[1] + 1;
        if (sum / count == node.val) { // the average, rounded down
            matches++;
        }
        return new int[] {sum, count};
    }
}
