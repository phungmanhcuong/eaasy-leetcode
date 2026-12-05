class Solution {
    public TreeNode sufficientSubset(TreeNode root, int limit) {
        if (root == null) {
            return null;
        }
        if (root.left == null && root.right == null) {
            return root.val < limit ? null : root; // a leaf: its path sum is decided here
        }
        root.left = sufficientSubset(root.left, limit - root.val); // what the rest of the path must still reach
        root.right = sufficientSubset(root.right, limit - root.val);
        // an inner node is kept iff some root-to-leaf path through it survived
        return root.left == null && root.right == null ? null : root;
    }
}
