class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        walk(root, res);
        return res;
    }

    private void walk(TreeNode node, List<Integer> res) {
        if (node == null) {
            return;
        }
        walk(node.left, res);
        walk(node.right, res);
        res.add(node.val); // the node last
    }
}
