class Solution {
    public List<TreeNode> delNodes(TreeNode root, int[] to_delete) {
        Set<Integer> doomed = new HashSet<>();
        for (int v : to_delete) {
            doomed.add(v);
        }
        List<TreeNode> forest = new ArrayList<>();
        if (!doomed.contains(root.val)) {
            forest.add(root);
        }
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.pop();
            boolean deleted = doomed.contains(node.val);
            TreeNode left = node.left;
            TreeNode right = node.right;
            for (TreeNode child : new TreeNode[] {left, right}) {
                if (child == null) {
                    continue;
                }
                stack.push(child);
                if (deleted && !doomed.contains(child.val)) {
                    forest.add(child); // it loses its parent: a new root
                }
            }
            // cut the links: away from a deleted node, and towards deleted children
            if (deleted || (left != null && doomed.contains(left.val))) {
                node.left = null;
            }
            if (deleted || (right != null && doomed.contains(right.val))) {
                node.right = null;
            }
        }
        return forest;
    }
}
