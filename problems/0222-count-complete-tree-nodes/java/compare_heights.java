class Solution {
    public int countNodes(TreeNode root) {
        if (root == null) {
            return 0;
        }
        int left = height(root.left);
        int right = height(root.right);
        if (left == right) {
            // the left subtree is perfect with `left` levels: 2^left - 1 nodes, plus the root
            return (1 << left) + countNodes(root.right);
        }
        // the last level ends inside the left subtree: the right subtree is perfect with `right` levels
        return (1 << right) + countNodes(root.left);
    }

    /** Number of levels, found by walking down the left edge (valid in a complete tree). */
    private int height(TreeNode node) {
        int h = 0;
        for (; node != null; node = node.left) {
            h++;
        }
        return h;
    }
}
