class Solution {
    public TreeNode insertIntoBST(TreeNode root, int val) {
        TreeNode leaf = new TreeNode(val);
        if (root == null) {
            return leaf;
        }
        TreeNode node = root;
        while (true) {
            if (val < node.val) {
                if (node.left == null) {
                    node.left = leaf;
                    break;
                }
                node = node.left;
            } else {
                if (node.right == null) {
                    node.right = leaf;
                    break;
                }
                node = node.right;
            }
        }
        return root;
    }
}
