class Solution {
    public int sumNumbers(TreeNode root) {
        return sum(root, 0);
    }

    /** Sum of all root-to-leaf numbers below `node`, given the digits collected above it. */
    private int sum(TreeNode node, int prefix) {
        if (node == null) {
            return 0;
        }
        int number = prefix * 10 + node.val; // append this node's digit
        if (node.left == null && node.right == null) {
            return number; // a leaf completes one number
        }
        return sum(node.left, number) + sum(node.right, number);
    }
}
