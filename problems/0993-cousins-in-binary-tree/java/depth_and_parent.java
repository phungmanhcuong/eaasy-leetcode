class Solution {
    public boolean isCousins(TreeNode root, int x, int y) {
        int[] depth = new int[2]; // for x and for y
        int[] parent = new int[2];
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        int level = 0;
        while (!queue.isEmpty()) {
            for (int k = queue.size(); k > 0; k--) {
                TreeNode node = queue.poll();
                for (TreeNode child : new TreeNode[] {node.left, node.right}) {
                    if (child == null) {
                        continue;
                    }
                    if (child.val == x) {
                        depth[0] = level + 1;
                        parent[0] = node.val;
                    } else if (child.val == y) {
                        depth[1] = level + 1;
                        parent[1] = node.val;
                    }
                    queue.add(child);
                }
            }
            level++;
        }
        // the root has depth 0 and no parent: it cannot be a cousin
        return depth[0] == depth[1] && depth[0] > 0 && parent[0] != parent[1];
    }
}
