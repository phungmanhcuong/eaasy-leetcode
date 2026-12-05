class Solution {
    public void recoverTree(TreeNode root) {
        TreeNode first = null;
        TreeNode second = null;
        TreeNode prev = null;
        TreeNode node = root;
        while (node != null) {
            if (node.left != null) {
                TreeNode pred = node.left;
                while (pred.right != null && pred.right != node) {
                    pred = pred.right;
                }
                if (pred.right == null) {
                    pred.right = node; // thread back to node, then go left
                    node = node.left;
                    continue;
                }
                pred.right = null; // the left subtree is done: remove the thread and visit node
            }
            if (prev != null && prev.val > node.val) {
                if (first == null) {
                    first = prev;
                }
                second = node;
            }
            prev = node;
            node = node.right;
        }
        int tmp = first.val;
        first.val = second.val;
        second.val = tmp;
    }
}
