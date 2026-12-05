class Solution {
    public int sumRootToLeaf(TreeNode root) {
        int total = 0;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> values = new ArrayDeque<>(); // the number read from the root down to the node
        nodes.push(root);
        values.push(root.val);
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            int value = values.pop();
            if (node.left == null && node.right == null) {
                total += value;
            }
            if (node.left != null) {
                nodes.push(node.left);
                values.push(value * 2 + node.left.val); // append one bit
            }
            if (node.right != null) {
                nodes.push(node.right);
                values.push(value * 2 + node.right.val);
            }
        }
        return total;
    }
}
