class FindElements {
    private final Set<Integer> values = new HashSet<>();

    public FindElements(TreeNode root) {
        Deque<TreeNode> stack = new ArrayDeque<>();
        root.val = 0;
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            values.add(node.val);
            if (node.left != null) {
                node.left.val = 2 * node.val + 1; // the rule that built the original tree
                stack.push(node.left);
            }
            if (node.right != null) {
                node.right.val = 2 * node.val + 2;
                stack.push(node.right);
            }
        }
    }

    public boolean find(int target) {
        return values.contains(target);
    }
}
