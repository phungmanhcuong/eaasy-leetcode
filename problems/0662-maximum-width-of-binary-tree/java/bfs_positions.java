class Solution {
    public int widthOfBinaryTree(TreeNode root) {
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Long> positions = new ArrayDeque<>(); // position of each node within its level
        nodes.add(root);
        positions.add(0L);
        long best = 0;
        while (!nodes.isEmpty()) {
            int size = nodes.size();
            long first = positions.peek();
            long last = first;
            for (int i = 0; i < size; i++) {
                TreeNode node = nodes.poll();
                last = positions.poll();
                long rel = last - first; // renumber from the leftmost node: positions stay small
                if (node.left != null) {
                    nodes.add(node.left);
                    positions.add(2 * rel);
                }
                if (node.right != null) {
                    nodes.add(node.right);
                    positions.add(2 * rel + 1);
                }
            }
            best = Math.max(best, last - first + 1);
        }
        return (int) best;
    }
}
