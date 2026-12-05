class Solution {
    public int goodNodes(TreeNode root) {
        int good = 0;
        Deque<Object[]> stack = new ArrayDeque<>(); // {node, largest value on the path above it}
        stack.push(new Object[] {root, Integer.MIN_VALUE});
        while (!stack.isEmpty()) {
            Object[] s = stack.pop();
            TreeNode node = (TreeNode) s[0];
            int pathMax = (int) s[1];
            if (node.val >= pathMax) {
                good++; // nothing above it is bigger
            }
            int next = Math.max(pathMax, node.val);
            if (node.left != null) {
                stack.push(new Object[] {node.left, next});
            }
            if (node.right != null) {
                stack.push(new Object[] {node.right, next});
            }
        }
        return good;
    }
}
