class Solution {
    public boolean isEvenOddTree(TreeNode root) {
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int level = 0;
        while (!queue.isEmpty()) {
            int size = queue.size();
            int prev = level % 2 == 0 ? Integer.MIN_VALUE : Integer.MAX_VALUE;
            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();
                int v = node.val;
                if (level % 2 == 0) { // even level: odd values, strictly increasing
                    if (v % 2 == 0 || v <= prev) {
                        return false;
                    }
                } else { // odd level: even values, strictly decreasing
                    if (v % 2 == 1 || v >= prev) {
                        return false;
                    }
                }
                prev = v;
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            level++;
        }
        return true;
    }
}
