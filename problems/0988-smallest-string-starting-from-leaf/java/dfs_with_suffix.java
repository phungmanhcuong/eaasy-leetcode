class Solution {
    public String smallestFromLeaf(TreeNode root) {
        String best = null;
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<String> suffixes = new ArrayDeque<>(); // the string from the node up to the root
        nodes.push(root);
        suffixes.push(String.valueOf((char) ('a' + root.val)));
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            String s = suffixes.pop();
            if (node.left == null && node.right == null) {
                if (best == null || s.compareTo(best) < 0) {
                    best = s; // only complete leaf-to-root strings are compared
                }
            }
            if (node.left != null) {
                nodes.push(node.left);
                suffixes.push((char) ('a' + node.left.val) + s);
            }
            if (node.right != null) {
                nodes.push(node.right);
                suffixes.push((char) ('a' + node.right.val) + s);
            }
        }
        return best;
    }
}
