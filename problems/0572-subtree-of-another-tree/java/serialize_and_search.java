class Solution {
    public boolean isSubtree(TreeNode root, TreeNode subRoot) {
        StringBuilder big = new StringBuilder();
        StringBuilder small = new StringBuilder();
        write(root, big);
        write(subRoot, small);
        return big.indexOf(small.toString()) >= 0;
    }

    /** Preorder with a marker for null children; every value starts with ',' so that 12 cannot match 2. */
    private void write(TreeNode node, StringBuilder sb) {
        if (node == null) {
            sb.append(",#");
            return;
        }
        sb.append(',').append(node.val);
        write(node.left, sb);
        write(node.right, sb);
    }
}
