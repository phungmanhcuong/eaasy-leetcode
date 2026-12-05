class Solution {
    public boolean isCompleteTree(TreeNode root) {
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> indices = new ArrayDeque<>();
        nodes.add(root);
        indices.add(1);
        int count = 0;
        int largest = 0;
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.poll();
            int index = indices.poll();
            count++;
            largest = Math.max(largest, index);
            if (index > 200) {
                return false; // at most 100 nodes: such an index cannot occur in a complete tree
            }
            if (node.left != null) {
                nodes.add(node.left);
                indices.add(2 * index);
            }
            if (node.right != null) {
                nodes.add(node.right);
                indices.add(2 * index + 1);
            }
        }
        return largest == count; // the indices 1..count are all used
    }
}
