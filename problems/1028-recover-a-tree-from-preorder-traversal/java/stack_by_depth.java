class Solution {
    public TreeNode recoverFromPreorder(String traversal) {
        Deque<TreeNode> path = new ArrayDeque<>(); // the nodes from the root down to the last node read
        int i = 0;
        int n = traversal.length();
        while (i < n) {
            int depth = 0;
            while (traversal.charAt(i) == '-') {
                depth++;
                i++;
            }
            int value = 0;
            while (i < n && Character.isDigit(traversal.charAt(i))) {
                value = value * 10 + (traversal.charAt(i) - '0');
                i++;
            }
            TreeNode node = new TreeNode(value);
            while (path.size() > depth) {
                path.pop(); // climb back until the top of the path is the parent (at depth - 1)
            }
            if (!path.isEmpty()) {
                TreeNode parent = path.peek();
                if (parent.left == null) {
                    parent.left = node; // an only child is the left child
                } else {
                    parent.right = node;
                }
            }
            path.push(node);
        }
        return path.peekLast(); // the bottom of the stack is the root
    }
}
