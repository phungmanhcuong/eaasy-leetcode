class Solution {
    private int best = Integer.MIN_VALUE; // best path found anywhere in the tree

    public int maxPathSum(TreeNode root) {
        gain(root);
        return best;
    }

    /** Largest sum of a path that starts at `node` and goes only downwards (at least the node itself). */
    private int gain(TreeNode node) {
        if (node == null) {
            return 0;
        }
        int left = Math.max(gain(node.left), 0); // a negative arm is better left out
        int right = Math.max(gain(node.right), 0);
        best = Math.max(best, node.val + left + right); // the path that bends at this node
        return node.val + Math.max(left, right); // towards the parent only one arm can continue
    }
}
