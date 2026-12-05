class Solution {
    public boolean flipEquiv(TreeNode root1, TreeNode root2) {
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        canonical(root1, a);
        canonical(root2, b);
        return a.equals(b);
    }

    /** Preorder with the child of smaller value first; -1 marks an absent child. */
    private void canonical(TreeNode node, List<Integer> out) {
        if (node == null) {
            out.add(-1);
            return;
        }
        out.add(node.val);
        int left = node.left == null ? -1 : node.left.val;
        int right = node.right == null ? -1 : node.right.val;
        if (left <= right) {
            canonical(node.left, out);
            canonical(node.right, out);
        } else {
            canonical(node.right, out);
            canonical(node.left, out);
        }
    }
}
