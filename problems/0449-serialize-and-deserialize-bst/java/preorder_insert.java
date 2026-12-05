class Codec {
    public String serialize(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (root != null) {
            stack.push(root);
        }
        while (!stack.isEmpty()) { // iterative preorder
            TreeNode node = stack.pop();
            if (sb.length() > 0) {
                sb.append(',');
            }
            sb.append(node.val);
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
        }
        return sb.toString();
    }

    public TreeNode deserialize(String data) {
        if (data.isEmpty()) {
            return null;
        }
        TreeNode root = null;
        for (String token : data.split(",")) {
            int v = Integer.parseInt(token);
            if (root == null) {
                root = new TreeNode(v);
                continue;
            }
            TreeNode node = root; // ordinary BST insertion; in preorder a parent always arrives before its children
            while (true) {
                if (v < node.val) {
                    if (node.left == null) {
                        node.left = new TreeNode(v);
                        break;
                    }
                    node = node.left;
                } else {
                    if (node.right == null) {
                        node.right = new TreeNode(v);
                        break;
                    }
                    node = node.right;
                }
            }
        }
        return root;
    }
}
