class Solution {
    public List<String> binaryTreePaths(TreeNode root) {
        List<String> res = new ArrayList<>();
        walk(root, new ArrayList<>(), res);
        return res;
    }

    private void walk(TreeNode node, List<String> path, List<String> res) {
        if (node == null) {
            return;
        }
        path.add(String.valueOf(node.val)); // step onto the node
        if (node.left == null && node.right == null) {
            res.add(String.join("->", path)); // a leaf completes one path
        } else {
            walk(node.left, path, res);
            walk(node.right, path, res);
        }
        path.remove(path.size() - 1); // step back
    }
}
