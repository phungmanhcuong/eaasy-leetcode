class Solution {
    /**
     * Returns: the LCA if both targets are below `root`; the one target that is below `root` if only one is;
     * null if neither is.
     */
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        if (root == null || root == p || root == q) {
            return root; // a target is found: nothing below it can be a better answer
        }
        TreeNode left = lowestCommonAncestor(root.left, p, q);
        TreeNode right = lowestCommonAncestor(root.right, p, q);
        if (left != null && right != null) {
            return root; // one target on each side: this node is where their paths meet
        }
        return left != null ? left : right; // pass up whatever was found (or null)
    }
}
