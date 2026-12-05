class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        walk(root, res);
        return res;
    }

    private void walk(TreeNode node, List<Integer> res) {
        if (node == null) {
            return;
        }
        walk(node.left, res);
        res.add(node.val);
        walk(node.right, res);
    }
}
