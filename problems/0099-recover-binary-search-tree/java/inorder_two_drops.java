class Solution {
    public void recoverTree(TreeNode root) {
        TreeNode first = null; // the larger of the two misplaced nodes (seen first in inorder)
        TreeNode second = null; // the smaller one
        TreeNode prev = null;
        Deque<TreeNode> stack = new ArrayDeque<>();
        TreeNode node = root;
        while (node != null || !stack.isEmpty()) {
            while (node != null) {
                stack.push(node);
                node = node.left;
            }
            node = stack.pop();
            if (prev != null && prev.val > node.val) { // the sorted order drops here
                if (first == null) {
                    first = prev; // first drop: its left element is misplaced
                }
                second = node; // the latest drop's right element (overwritten if a second drop comes)
            }
            prev = node;
            node = node.right;
        }
        int tmp = first.val;
        first.val = second.val;
        second.val = tmp;
    }
}
