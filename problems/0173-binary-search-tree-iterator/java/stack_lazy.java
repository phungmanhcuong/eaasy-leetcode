class BSTIterator {
    private final Deque<TreeNode> stack = new ArrayDeque<>(); // nodes whose value is still to come, smallest on top

    public BSTIterator(TreeNode root) {
        pushLeftSpine(root);
    }

    public int next() {
        TreeNode node = stack.pop(); // the smallest value not returned yet
        pushLeftSpine(node.right); // everything in its right subtree comes next
        return node.val;
    }

    public boolean hasNext() {
        return !stack.isEmpty();
    }

    private void pushLeftSpine(TreeNode node) {
        while (node != null) {
            stack.push(node);
            node = node.left;
        }
    }
}
