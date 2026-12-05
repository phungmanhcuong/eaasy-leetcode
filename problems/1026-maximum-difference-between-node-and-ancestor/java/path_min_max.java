class Solution {
    public int maxAncestorDiff(TreeNode root) {
        int best = 0;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<int[]> ranges = new ArrayDeque<>(); // {smallest, largest} value on the path from the root
        nodes.push(root);
        ranges.push(new int[] {root.val, root.val});
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            int[] range = ranges.pop();
            int low = Math.min(range[0], node.val);
            int high = Math.max(range[1], node.val);
            best = Math.max(best, high - low); // the extremes of a path are an ancestor-descendant pair
            if (node.left != null) {
                nodes.push(node.left);
                ranges.push(new int[] {low, high});
            }
            if (node.right != null) {
                nodes.push(node.right);
                ranges.push(new int[] {low, high});
            }
        }
        return best;
    }
}
