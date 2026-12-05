class Solution {
    public List<Integer> preorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        TreeNode node = root;
        while (node != null) {
            if (node.left == null) {
                res.add(node.val);
                node = node.right;
                continue;
            }
            TreeNode pred = node.left; // rightmost node of the left subtree
            while (pred.right != null && pred.right != node) {
                pred = pred.right;
            }
            if (pred.right == null) {
                res.add(node.val); // first visit: record BEFORE going left (inorder records on the second visit)
                pred.right = node;
                node = node.left;
            } else {
                pred.right = null; // second visit: remove the thread, go right
                node = node.right;
            }
        }
        return res;
    }
}
