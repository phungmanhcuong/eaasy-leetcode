class Solution {
    public List<List<Integer>> levelOrder(TreeNode root) {
        List<List<Integer>> res = new ArrayList<>();
        walk(root, 0, res);
        return res;
    }

    private void walk(TreeNode node, int depth, List<List<Integer>> res) {
        if (node == null) {
            return;
        }
        if (depth == res.size()) {
            res.add(new ArrayList<>()); // first node met at this depth
        }
        res.get(depth).add(node.val);
        walk(node.left, depth + 1, res); // left before right keeps each level in left-to-right order
        walk(node.right, depth + 1, res);
    }
}
