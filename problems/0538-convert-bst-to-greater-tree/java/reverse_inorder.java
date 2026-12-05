class Solution {
    private int sum = 0; // sum of all keys visited so far: every key greater than the next one visited

    public TreeNode convertBST(TreeNode root) {
        if (root != null) {
            convertBST(root.right); // larger keys first
            sum += root.val;
            root.val = sum; // the node's own key plus everything greater
            convertBST(root.left);
        }
        return root;
    }
}
