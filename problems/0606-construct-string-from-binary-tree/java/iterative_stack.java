class Solution {
    public String tree2str(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        Deque<TreeNode> stack = new ArrayDeque<>();
        Set<TreeNode> opened = new HashSet<>(); // nodes whose text has been started
        stack.push(root);
        while (!stack.isEmpty()) {
            TreeNode node = stack.peek();
            if (opened.contains(node)) {
                stack.pop(); // second visit: everything below is written, close the bracket
                sb.append(')');
                continue;
            }
            opened.add(node);
            sb.append('(').append(node.val);
            if (node.left == null && node.right != null) {
                sb.append("()"); // the missing left child must be shown
            }
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left); // on top: written first
            }
        }
        return sb.substring(1, sb.length() - 1); // the root is written without its own brackets
    }
}
