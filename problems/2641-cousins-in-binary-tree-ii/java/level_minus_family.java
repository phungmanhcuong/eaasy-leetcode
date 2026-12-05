class Solution {
    public TreeNode replaceValueInTree(TreeNode root) {
        root.val = 0; // the root has no cousins
        List<TreeNode> level = new ArrayList<>();
        level.add(root);
        while (!level.isEmpty()) {
            long nextSum = 0; // the sum of all values on the next level
            for (TreeNode v : level) {
                nextSum += (v.left != null ? v.left.val : 0) + (v.right != null ? v.right.val : 0);
            }
            List<TreeNode> next = new ArrayList<>();
            for (TreeNode v : level) {
                long family = (v.left != null ? v.left.val : 0) + (v.right != null ? v.right.val : 0);
                for (TreeNode c : new TreeNode[] {v.left, v.right}) {
                    if (c != null) {
                        c.val = (int) (nextSum - family); // everyone on that level except the siblings
                        next.add(c);
                    }
                }
            }
            level = next;
        }
        return root;
    }
}
