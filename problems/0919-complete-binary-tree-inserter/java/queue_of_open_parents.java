class CBTInserter {
    private final TreeNode root;
    private final Deque<TreeNode> open = new ArrayDeque<>(); // nodes with fewer than two children, in level order

    public CBTInserter(TreeNode root) {
        this.root = root;
        Deque<TreeNode> queue = new ArrayDeque<>();
        queue.add(root);
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node.left == null || node.right == null) {
                open.add(node);
            }
            if (node.left != null) {
                queue.add(node.left);
            }
            if (node.right != null) {
                queue.add(node.right);
            }
        }
    }

    public int insert(int val) {
        TreeNode node = new TreeNode(val);
        TreeNode parent = open.peek(); // the first node in level order that has room
        if (parent.left == null) {
            parent.left = node;
        } else {
            parent.right = node;
            open.poll(); // now complete
        }
        open.add(node); // the new node will take children after all the earlier ones
        return parent.val;
    }

    public TreeNode get_root() {
        return root;
    }
}
