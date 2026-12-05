class Solution {
    public boolean flipEquiv(TreeNode root1, TreeNode root2) {
        if (root1 == null || root2 == null) {
            return root1 == root2; // both must be absent
        }
        if (root1.val != root2.val) {
            return false;
        }
        // values are unique, so at most one of the two pairings can succeed
        return flipEquiv(root1.left, root2.left) && flipEquiv(root1.right, root2.right)
            || flipEquiv(root1.left, root2.right) && flipEquiv(root1.right, root2.left);
    }
}
