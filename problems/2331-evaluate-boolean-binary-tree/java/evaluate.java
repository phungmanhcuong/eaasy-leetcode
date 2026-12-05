class Solution {
    public boolean evaluateTree(TreeNode root) {
        if (root.left == null) {
            return root.val == 1; // a leaf: 0 is false, 1 is true
        }
        boolean a = evaluateTree(root.left);
        boolean b = evaluateTree(root.right);
        return root.val == 2 ? a || b : a && b; // 2 is OR, 3 is AND
    }
}
