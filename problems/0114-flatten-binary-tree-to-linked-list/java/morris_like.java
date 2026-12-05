class Solution {
    public void flatten(TreeNode root) {
        TreeNode node = root;
        while (node != null) {
            if (node.left != null) {
                // the last node of the left subtree in preorder: its rightmost node
                TreeNode last = node.left;
                while (last.right != null) {
                    last = last.right;
                }
                last.right = node.right; // the right subtree continues after the left subtree
                node.right = node.left; // the left subtree becomes the right one
                node.left = null;
            }
            node = node.right;
        }
    }
}
