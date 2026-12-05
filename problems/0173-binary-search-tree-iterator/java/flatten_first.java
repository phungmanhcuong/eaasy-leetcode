class BSTIterator {
    private final List<Integer> values = new ArrayList<>();
    private int pos = 0;

    public BSTIterator(TreeNode root) {
        inorder(root);
    }

    public int next() {
        return values.get(pos++);
    }

    public boolean hasNext() {
        return pos < values.size();
    }

    private void inorder(TreeNode node) {
        if (node == null) {
            return;
        }
        inorder(node.left);
        values.add(node.val);
        inorder(node.right);
    }
}
