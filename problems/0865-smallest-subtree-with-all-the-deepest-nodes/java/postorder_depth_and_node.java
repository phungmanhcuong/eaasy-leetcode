class Solution {
    private TreeNode answer;

    public TreeNode subtreeWithAllDeepest(TreeNode root) {
        return visit(root).node;
    }

    private static class Result {
        final int height; // number of nodes on the longest downward path
        final TreeNode node; // smallest subtree containing all the deepest nodes of this subtree

        Result(int height, TreeNode node) {
            this.height = height;
            this.node = node;
        }
    }

    private Result visit(TreeNode node) {
        if (node == null) {
            return new Result(0, null);
        }
        Result left = visit(node.left);
        Result right = visit(node.right);
        if (left.height == right.height) {
            return new Result(left.height + 1, node); // deepest nodes on both sides: this node joins them
        }
        Result deeper = left.height > right.height ? left : right;
        return new Result(deeper.height + 1, deeper.node); // all the deepest nodes are on one side
    }
}
