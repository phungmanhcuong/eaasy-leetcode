class Solution {
    public TreeNode addOneRow(TreeNode root, int val, int depth) {
        if (depth == 1) {
            TreeNode top = new TreeNode(val);
            top.left = root; // the old tree becomes the left subtree of the new root
            return top;
        }
        Deque<TreeNode> level = new ArrayDeque<>();
        level.add(root);
        for (int d = 1; d < depth - 1; d++) { // walk down to the level whose children will be replaced
            for (int size = level.size(); size > 0; size--) {
                TreeNode node = level.poll();
                if (node.left != null) {
                    level.add(node.left);
                }
                if (node.right != null) {
                    level.add(node.right);
                }
            }
        }
        for (TreeNode node : level) {
            TreeNode left = new TreeNode(val);
            left.left = node.left; // the old left subtree hangs on the left of the new left node
            node.left = left;
            TreeNode right = new TreeNode(val);
            right.right = node.right; // the old right subtree hangs on the right of the new right node
            node.right = right;
        }
        return root;
    }
}
