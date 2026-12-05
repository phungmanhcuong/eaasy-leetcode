class CBTInserter {
    private final List<TreeNode> nodes = new ArrayList<>(); // all nodes in level order: a heap layout

    public CBTInserter(TreeNode root) {
        nodes.add(root);
        for (int i = 0; i < nodes.size(); i++) { // the list grows while it is being read
            TreeNode node = nodes.get(i);
            if (node.left != null) {
                nodes.add(node.left);
            }
            if (node.right != null) {
                nodes.add(node.right);
            }
        }
    }

    public int insert(int val) {
        TreeNode node = new TreeNode(val);
        int index = nodes.size(); // the position the new node takes
        TreeNode parent = nodes.get((index - 1) / 2);
        if (index % 2 == 1) {
            parent.left = node; // odd indices are left children
        } else {
            parent.right = node;
        }
        nodes.add(node);
        return parent.val;
    }

    public TreeNode get_root() {
        return nodes.get(0);
    }
}
