class Solution {
    public final TreeNode getTargetCopy(final TreeNode original, final TreeNode cloned, final TreeNode target) {
        Deque<TreeNode[]> stack = new ArrayDeque<>(); // pairs of nodes at the same place in both trees
        stack.push(new TreeNode[] {original, cloned});
        while (!stack.isEmpty()) {
            TreeNode[] pair = stack.pop();
            if (pair[0] == target) {
                return pair[1]; // compare node identity, not values: values may repeat in general
            }
            if (pair[0].left != null) {
                stack.push(new TreeNode[] {pair[0].left, pair[1].left});
            }
            if (pair[0].right != null) {
                stack.push(new TreeNode[] {pair[0].right, pair[1].right});
            }
        }
        return null;
    }
}
