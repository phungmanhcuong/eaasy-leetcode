class Solution {
    public int findBottomLeftValue(TreeNode root) {
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        TreeNode last = root;
        while (!queue.isEmpty()) {
            last = queue.poll();
            if (last.right != null) {
                queue.add(last.right); // right before left: every level is visited from right to left
            }
            if (last.left != null) {
                queue.add(last.left);
            }
        }
        return last.val; // the last node of the last level, read right to left: its leftmost node
    }
}
