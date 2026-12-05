class Solution {
    public boolean isSymmetric(TreeNode root) {
        return mirror(root.left, root.right);
    }

    /** Is tree a the mirror image of tree b? */
    private boolean mirror(TreeNode a, TreeNode b) {
        if (a == null || b == null) {
            return a == b;
        }
        // outer children face each other, and so do the inner children
        return a.val == b.val && mirror(a.left, b.right) && mirror(a.right, b.left);
    }
}
