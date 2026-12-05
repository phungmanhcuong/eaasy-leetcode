class Solution {
    public int findSecondMinimumValue(TreeNode root) {
        TreeSet<Integer> values = new TreeSet<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            values.add(node.val);
            if (node.left != null) {
                stack.push(node.left);
                stack.push(node.right); // a node has zero or two children
            }
        }
        Integer second = values.higher(values.first());
        return second == null ? -1 : second;
    }
}
