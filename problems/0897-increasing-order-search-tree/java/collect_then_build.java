class Solution {
    public TreeNode increasingBST(TreeNode root) {
        List<Integer> values = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;
        while (node != null || !stack.isEmpty()) { // iterative inorder
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            values.add(node.val);
            node = node.right;
        }
        TreeNode dummy = new TreeNode(0);
        TreeNode tail = dummy;
        for (int v : values) {
            tail.right = new TreeNode(v);
            tail = tail.right;
        }
        return dummy.right;
    }
}
