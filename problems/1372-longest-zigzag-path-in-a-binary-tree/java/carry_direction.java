class Solution {
    public int longestZigZag(TreeNode root) {
        int best = 0;
        Deque<Object[]> stack = new ArrayDeque<>(); // {node, length of the zigzag ending here, came from the left?}
        stack.push(new Object[] {root, 0, Boolean.FALSE});
        while (!stack.isEmpty()) {
            Object[] s = stack.pop();
            TreeNode node = (TreeNode) s[0];
            int len = (int) s[1];
            boolean wentLeft = (boolean) s[2];
            best = Math.max(best, len);
            if (node.left != null) {
                // turning left after a right step extends the zigzag; otherwise it restarts with this edge
                stack.push(new Object[] {node.left, wentLeft ? 1 : len + 1, Boolean.TRUE});
            }
            if (node.right != null) {
                stack.push(new Object[] {node.right, wentLeft ? len + 1 : 1, Boolean.FALSE});
            }
        }
        return best;
    }
}
