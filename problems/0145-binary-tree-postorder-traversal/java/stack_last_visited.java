class Solution {
    public List<Integer> postorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;
        TreeNode last = null; // the node recorded most recently
        while (node != null || !stack.isEmpty()) {
            while (node != null) { // go left as far as possible
                stack.push(node);
                node = node.left;
            }
            TreeNode top = stack.peek();
            if (top.right != null && top.right != last) {
                node = top.right; // the right subtree has not been done yet: do it first
            } else {
                res.add(top.val); // both subtrees are done
                last = stack.pop();
            }
        }
        return res;
    }
}
