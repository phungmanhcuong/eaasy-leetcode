class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>(); // nodes whose left side is being visited
        TreeNode node = root;
        while (node != null || !stack.isEmpty()) {
            while (node != null) { // go left as far as possible
                stack.push(node);
                node = node.left;
            }
            node = stack.pop(); // its left side is done: visit it
            res.add(node.val);
            node = node.right; // then its right side
        }
        return res;
    }
}
