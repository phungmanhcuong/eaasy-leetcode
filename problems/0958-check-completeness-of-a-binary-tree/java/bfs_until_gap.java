class Solution {
    public boolean isCompleteTree(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>(); // LinkedList accepts null entries
        queue.add(root);
        boolean gap = false;
        while (!queue.isEmpty()) {
            TreeNode node = queue.poll();
            if (node == null) {
                gap = true; // from here on only missing positions may follow
            } else {
                if (gap) {
                    return false; // a node after a missing position
                }
                queue.add(node.left);
                queue.add(node.right);
            }
        }
        return true;
    }
}
