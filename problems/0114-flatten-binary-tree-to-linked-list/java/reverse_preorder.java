class Solution {
    private TreeNode next = null; // the node that follows the current one in the flattened list

    public void flatten(TreeNode root) {
        if (root == null) {
            return;
        }
        flatten(root.right); // right, left, node: the exact reverse of preorder
        flatten(root.left);
        root.right = next;
        root.left = null;
        next = root;
    }
}
