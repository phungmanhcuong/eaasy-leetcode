class Solution {
    public List<List<Integer>> levelOrderBottom(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        walk(root, 0, res);
        Collections.reverse(res);
        return res;
    }

    private void walk(TreeNode node, int depth, List<List<Integer>> res) {
        if (node == null) {
            return;
        }
        if (depth == res.size()) {
            res.add(new ArrayList<>());
        }
        res.get(depth).add(node.val);
        walk(node.left, depth + 1, res);
        walk(node.right, depth + 1, res);
    }
}
