class Solution {
    public int sumNumbers(TreeNode root) {
        Deque<TreeNode> nodes = new ArrayDeque<>();
        Deque<Integer> numbers = new ArrayDeque<>(); // the number formed down to the node at the same position
        nodes.push(root);
        numbers.push(root.val);
        int total = 0;
        while (!nodes.isEmpty()) {
            TreeNode node = nodes.pop();
            int number = numbers.pop();
            if (node.left == null && node.right == null) {
                total += number;
            }
            if (node.left != null) {
                nodes.push(node.left);
                numbers.push(number * 10 + node.left.val);
            }
            if (node.right != null) {
                nodes.push(node.right);
                numbers.push(number * 10 + node.right.val);
            }
        }
        return total;
    }
}
