class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> res = new ArrayList<>();
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<String> paths = new ArrayDeque<>(); // the text of the path down to the node at the same position
        nodes.push(root);
        paths.push(String.valueOf(root.val));
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            String path = paths.pop();
            if (node.left == null && node.right == null) {
                res.add(path);
            }
            if (node.left != null) {
                nodes.push(node.left);
                paths.push(path + "->" + node.left.val);
            }
            if (node.right != null) {
                nodes.push(node.right);
                paths.push(path + "->" + node.right.val);
            }
        }
        return res;
    }
}
