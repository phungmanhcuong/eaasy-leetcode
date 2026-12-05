class Solution {
    public List<Integer> rightSideView(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        walk(root, 0, res);
        return res;
    }

    private void walk(TreeNode node, int depth, List<Integer> res) {
        if (node == null) {
            return;
        }
        if (depth == res.size()) {
            res.add(node.val); // the first node reached at this depth is the rightmost one
        }
        walk(node.right, depth + 1, res); // right before left
        walk(node.left, depth + 1, res);
    }
}
