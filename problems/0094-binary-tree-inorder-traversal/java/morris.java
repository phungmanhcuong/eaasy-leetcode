class Solution {
    public List<Integer> inorderTraversal(TreeNode root) {
        List<Integer> res = new ArrayList<>();
        TreeNode node = root;
        while (node != null) {
            if (node.left == null) {
                res.add(node.val);
                node = node.right;
                continue;
            }
            // the node visited just before `node`: the rightmost node of its left subtree
            TreeNode pred = node.left;
            while (pred.right != null && pred.right != node) {
                pred = pred.right;
            }
            if (pred.right == null) {
                pred.right = node; // first visit: leave a thread back to node, then go left
                node = node.left;
            } else {
                pred.right = null; // second visit: the left side is done, remove the thread
                res.add(node.val);
                node = node.right;
            }
        }
        return res;
    }
}
