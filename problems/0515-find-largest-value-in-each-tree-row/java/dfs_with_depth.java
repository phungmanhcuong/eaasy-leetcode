class Solution {
    private final List<Integer> res = new ArrayList<>();

    public List<Integer> largestValues(TreeNode root) {
        visit(root, 0);
        return res;
    }

    private void visit(TreeNode node, int depth) {
        if (node == null) {
            return;
        }
        if (depth == res.size()) {
            res.add(node.val); // the first node seen at this depth
        } else {
            res.set(depth, Math.max(res.get(depth), node.val));
        }
        visit(node.left, depth + 1);
        visit(node.right, depth + 1);
    }
}
