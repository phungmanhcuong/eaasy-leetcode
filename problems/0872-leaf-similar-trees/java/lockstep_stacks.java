class Solution {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        Deque<TreeNode> s1 = new ArrayDeque<>();
        Deque<TreeNode> s2 = new ArrayDeque<>();
        s1.push(root1);
        s2.push(root2);
        while (!s1.isEmpty() && !s2.isEmpty()) {
            if (nextLeaf(s1) != nextLeaf(s2)) {
                return false;
            }
        }
        return s1.isEmpty() && s2.isEmpty(); // both must run out of leaves together
    }

    /** Continues the DFS on this stack until the next leaf and returns its value. */
    private int nextLeaf(Deque<TreeNode> stack) {
        while (true) {
            TreeNode node = stack.pop();
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left); // pushed last, so it is explored first
            }
            if (node.left == null && node.right == null) {
                return node.val;
            }
        }
    }
}
