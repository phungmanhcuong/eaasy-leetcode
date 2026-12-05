class Solution {
    private TreeNode tail; // the last node of the chain built so far

    public TreeNode increasingBST(TreeNode root) {
        TreeNode dummy = new TreeNode(0); // its right child will be the smallest node
        tail = dummy;
        inorder(root);
        return dummy.right;
    }

    private void inorder(TreeNode node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        node.left = null; // its left subtree has been moved into the chain already
        tail.right = node;
        tail = node;
        inorder(node.right); // the right pointer is read here, before any later node overwrites it
    }
}
