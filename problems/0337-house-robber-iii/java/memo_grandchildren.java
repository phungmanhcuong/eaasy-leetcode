class Solution {
    private final Map<TreeNode, Integer> memo = new HashMap<>();

    public int rob(TreeNode root) {
        if (root == null) {
            return 0;
        }
        Integer known = memo.get(root);
        if (known != null) {
            return known;
        }
        int take = root.val; // rob this house: continue with the grandchildren
        if (root.left != null) {
            take += rob(root.left.left) + rob(root.left.right);
        }
        if (root.right != null) {
            take += rob(root.right.left) + rob(root.right.right);
        }
        int skip = rob(root.left) + rob(root.right); // leave it: continue with the children
        int res = Math.max(take, skip);
        memo.put(root, res);
        return res;
    }
}
