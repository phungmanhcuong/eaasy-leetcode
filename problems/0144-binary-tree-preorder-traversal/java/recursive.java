class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        walk(root, res);
        return res;
    }

    private void walk(TreeNode node, List<Integer> res) {
        if (node == null) {
            return;
        }
        res.add(node.val); // the node first
        walk(node.left, res);
        walk(node.right, res);
    }
}
