class Solution {
    public TreeNode deleteNode(TreeNode root, int key) {
        if (root == null) {
            return null; // key not found
        }
        if (key < root.val) {
            root.left = deleteNode(root.left, key);
        } else if (key > root.val) {
            root.right = deleteNode(root.right, key);
        } else if (root.left == null) {
            return root.right; // zero or one child: the child (or null) takes the node's place
        } else if (root.right == null) {
            return root.left;
        } else {
            TreeNode next = root.right; // inorder successor: the smallest key of the right subtree
            while (next.left != null) {
                next = next.left;
            }
            root.val = next.val; // take over its key ...
            root.right = deleteNode(root.right, next.val); // ... and delete it below (it has no left child)
        }
        return root;
    }
}
