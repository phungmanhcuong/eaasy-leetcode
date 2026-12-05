class Solution {
    private final List<Long> first = new ArrayList<>(); // position of the leftmost node on each depth
    private long best = 0;

    public int widthOfBinaryTree(TreeNode root) {
        visit(root, 0, 0);
        return (int) best;
    }

    private void visit(TreeNode node, int depth, long pos) {
        if (node == null) {
            return;
        }
        if (depth == first.size()) {
            first.add(pos); // left subtrees are visited first: this is the leftmost node of the depth
        }
        long rel = pos - first.get(depth); // the same shift for every node of this depth
        best = Math.max(best, rel + 1);
        visit(node.left, depth + 1, 2 * rel);
        visit(node.right, depth + 1, 2 * rel + 1);
    }
}
