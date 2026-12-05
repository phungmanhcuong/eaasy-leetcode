class Solution {
    public int countPairs(TreeNode root, int distance) {
        List<TreeNode> order = new ArrayList<>(); // parents before children
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            order.add(node);
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        Map<TreeNode, int[]> leaves = new HashMap<>(); // node -> count of leaves at distance d below it
        int pairs = 0;
        for (int i = order.size() - 1; i >= 0; i--) { // children before parents
            TreeNode node = order.get(i);
            int[] here = new int[distance + 1];
            if (node.left == null && node.right == null) {
                here[0] = 1; // a leaf is at distance 0 from itself
            } else {
                int[] l = node.left == null ? new int[distance + 1] : leaves.get(node.left);
                int[] r = node.right == null ? new int[distance + 1] : leaves.get(node.right);
                for (int a = 0; a < distance; a++) {
                    for (int b = 0; a + b + 2 <= distance; b++) {
                        pairs += l[a] * r[b]; // the path goes up to this node and down again
                    }
                }
                for (int d = 0; d < distance; d++) {
                    here[d + 1] = l[d] + r[d]; // one step further from the parent
                }
            }
            leaves.put(node, here);
        }
        return pairs;
    }
}
