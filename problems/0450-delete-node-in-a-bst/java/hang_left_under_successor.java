class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null;
        }
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
            return root;
        }
        if (key > root.val) {
            root.right = deleteNode(root.right, key);
            return root;
        }
        if (root.left == null) {
            return root.right;
        }
        if (root.right == null) {
            return root.left;
        }
        TreeNode smallest = root.right; // every key of the left subtree is smaller than this one
        while (smallest.left != null) {
            smallest = smallest.left;
        }
        smallest.left = root.left; // so the left subtree can hang there
        return root.right; // and the right subtree takes the node's place
    }
}
