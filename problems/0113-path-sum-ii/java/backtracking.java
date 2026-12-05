class Solution {
    public List<List<Integer>> pathSum(TreeNode root, int targetSum) {
        List<List<Integer>> res = new ArrayList<>();
        walk(root, targetSum, new ArrayList<>(), res);
        return res;
    }

    private void walk(TreeNode node, int rest, List<Integer> path, List<List<Integer>> res) {
        if (node == null) {
            return;
        }
        path.add(node.val); // step onto the node
        rest -= node.val;
        if (node.left == null && node.right == null && rest == 0) {
            res.add(new ArrayList<>(path)); // copy: the shared path keeps changing
        }
        walk(node.left, rest, path, res);
        walk(node.right, rest, path, res);
        path.remove(path.size() - 1); // step back
    }
}
