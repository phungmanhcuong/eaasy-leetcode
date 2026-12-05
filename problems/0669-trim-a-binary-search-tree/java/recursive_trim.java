class Solution {
    public TreeNode trimBST(TreeNode root, int low, int high) {
        if (root == null) {
            return null;
        }
        if (root.val < low) {
            return trimBST(root.right, low, high); // the node and its whole left subtree are too small
        }
        if (root.val > high) {
            return trimBST(root.left, low, high); // the node and its whole right subtree are too large
        }
        root.left = trimBST(root.left, low, high);
        root.right = trimBST(root.right, low, high);
        return root;
    }
}
