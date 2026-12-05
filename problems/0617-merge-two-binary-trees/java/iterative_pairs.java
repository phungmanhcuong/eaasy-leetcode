class Solution {
    public TreeNode mergeTrees(TreeNode root1, TreeNode root2) {
        if (root1 == null) {
            return root2;
        }
        if (root2 == null) {
            return root1;
        }
        Deque<TreeNode[]> stack = new ArrayDeque<>(); // pairs of nodes at the same position; both non-null
        stack.push(new TreeNode[] {root1, root2});
        while (!stack.isEmpty()) {
            TreeNode[] pair = stack.pop();
            TreeNode a = pair[0];
            TreeNode b = pair[1];
            a.val += b.val; // the first tree becomes the result
            if (a.left == null) {
                a.left = b.left; // adopt the whole subtree of the second tree
            } else if (b.left != null) {
                stack.push(new TreeNode[] {a.left, b.left});
            }
            if (a.right == null) {
                a.right = b.right;
            } else if (b.right != null) {
                stack.push(new TreeNode[] {a.right, b.right});
            }
        }
        return root1;
    }
}
