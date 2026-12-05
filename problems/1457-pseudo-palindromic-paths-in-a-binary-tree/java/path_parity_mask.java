class Solution {
    public int pseudoPalindromicPaths(TreeNode root) {
        int count = 0;
        Deque<Object[]> stack = new ArrayDeque<>(); // {node, parity mask of the digits above it}
        stack.push(new Object[] {root, 0});
        while (!stack.isEmpty()) {
            Object[] s = stack.pop();
            TreeNode node = (TreeNode) s[0];
            int mask = (int) s[1] ^ (1 << node.val); // flip this digit's "odd count" bit
            if (node.left == null && node.right == null) {
                if ((mask & (mask - 1)) == 0) {
                    count++; // at most one digit appears an odd number of times
                }
                continue;
            }
            if (node.left != null) {
                stack.push(new Object[] {node.left, mask});
            }
            if (node.right != null) {
                stack.push(new Object[] {node.right, mask});
            }
        }
        return count;
    }
}
