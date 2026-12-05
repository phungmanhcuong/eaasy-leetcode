class Solution {
    public int minDepth(TreeNode root) {
        if (root == null) {
            return 0;
        }
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int depth = 1;
        while (true) {
            for (int k = queue.size(); k > 0; k--) {
                TreeNode node = queue.poll();
                if (node.left == null && node.right == null) {
                    return depth; // levels are visited in order of depth: the first leaf is the nearest
                }
                if (node.left != null) {
                    queue.add(node.left);
                }
                if (node.right != null) {
                    queue.add(node.right);
                }
            }
            depth++;
        }
    }
}
