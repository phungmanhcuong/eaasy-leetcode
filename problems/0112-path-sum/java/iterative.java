class Solution {
    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> rests = new ArrayDeque<>(); // what is still needed below the node at the same position
        nodes.push(root);
        rests.push(targetSum - root.val);
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            int rest = rests.pop();
            if (node.left == null && node.right == null && rest == 0) {
                return true;
            }
            if (node.left != null) {
                nodes.push(node.left);
                rests.push(rest - node.left.val);
            }
            if (node.right != null) {
                nodes.push(node.right);
                rests.push(rest - node.right.val);
            }
        }
        return false;
    }
}
