class Solution {
    public boolean btreeGameWinningMove(TreeNode root, int n, int x) {
        TreeNode target = null;
        Deque<TreeNode> stack = new ArrayDeque<>();
        stack.push(root);
        while (target == null) {
            TreeNode node = stack.pop();
            if (node.val == x) {
                target = node;
            }
            if (node.left != null) {
                stack.push(node.left);
            }
            if (node.right != null) {
                stack.push(node.right);
            }
        }
        int left = size(target.left);
        int right = size(target.right);
        int above = n - left - right - 1; // everything reached through x's parent
        int largest = Math.max(above, Math.max(left, right));
        return largest > n / 2; // n is odd: more than half means a strict majority
    }

    private int size(TreeNode node) {
        int count = 0;
        Deque<TreeNode> stack = new ArrayDeque<>();
        if (node != null) {
            stack.push(node);
        }
        while (!stack.isEmpty()) {
            TreeNode cur = stack.pop();
            count++;
            if (cur.left != null) {
                stack.push(cur.left);
            }
            if (cur.right != null) {
                stack.push(cur.right);
            }
        }
        return count;
    }
}
