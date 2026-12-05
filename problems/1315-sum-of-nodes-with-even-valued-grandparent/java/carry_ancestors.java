class Solution {
    public int sumEvenGrandparent(TreeNode root) {
        int sum = 0;
        Deque<Object[]> stack = new ArrayDeque<>(); // {node, parent value, grandparent value}
        stack.push(new Object[] {root, 1, 1}); // 1: an odd stand-in for missing ancestors
        while (!stack.isEmpty()) {
            Object[] s = stack.pop();
            TreeNode node = (TreeNode) s[0];
            int parent = (int) s[1];
            int grand = (int) s[2];
            if (grand % 2 == 0) {
                sum += node.val;
            }
            if (node.left != null) {
                stack.push(new Object[] {node.left, node.val, parent});
            }
            if (node.right != null) {
                stack.push(new Object[] {node.right, node.val, parent});
            }
        }
        return sum;
    }
}
