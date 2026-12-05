class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false; // no node, no path
        }
        int rest = targetSum - root.val;
        if (root.left == null && root.right == null) {
            return rest == 0; // a leaf: the path ends here
        }
        return hasPathSum(root.left, rest) || hasPathSum(root.right, rest);
    }
}
