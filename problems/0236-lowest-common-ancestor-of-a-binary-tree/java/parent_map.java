class Solution {
    public TreeNode lowestCommonAncestor(TreeNode root, TreeNode p, TreeNode q) {
        Map<TreeNode, TreeNode> parent = new HashMap<>();
        parent.put(root, null);
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!parent.containsKey(p) || !parent.containsKey(q)) { // walk until both targets have been reached
            TreeNode node = stack.pop();
            if (node.left != null) {
                parent.put(node.left, node);
                stack.push(node.left);
            }
            if (node.right != null) {
                parent.put(node.right, node);
                stack.push(node.right);
            }
        }
        Set<TreeNode> ancestors = new HashSet<>();
        for (TreeNode node = p; node != null; node = parent.get(node)) {
            ancestors.add(node); // p and all its ancestors
        }
        TreeNode node = q;
        while (!ancestors.contains(node)) {
            node = parent.get(node); // climb from q until the chain of p is met
        }
        return node;
    }
}
