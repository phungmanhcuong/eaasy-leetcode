class Solution {
    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        if (depth == 1) {
            TreeNode top = new TreeNode(val);
            top.left = root;
            return top;
        }
        insert(root, val, depth, 1);
        return root;
    }

    private void insert(TreeNode node, int val, int depth, int current) {
        if (node == null) {
            return;
        }
        if (current == depth - 1) { // the parents of the new row
            TreeNode left = new TreeNode(val);
            left.left = node.left;
            node.left = left;
            TreeNode right = new TreeNode(val);
            right.right = node.right;
            node.right = right;
            return; // nothing deeper changes
        }
        insert(node.left, val, depth, current + 1);
        insert(node.right, val, depth, current + 1);
    }
}
