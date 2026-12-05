class Solution {
    private int maxDepth = -1;
    private int value;

    public int findBottomLeftValue(TreeNode root) {
        visit(root, 0);
        return value;
    }

    private void visit(TreeNode node, int depth) {
        if (node == null) {
            return;
        }
        if (depth > maxDepth) { // the first node reached at this depth is its leftmost one
            maxDepth = depth;
            value = node.val;
        }
        visit(node.left, depth + 1);
        visit(node.right, depth + 1);
    }
}
