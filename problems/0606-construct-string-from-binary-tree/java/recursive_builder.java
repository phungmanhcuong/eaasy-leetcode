class Solution {
    public String tree2str(TreeNode root) {
        StringBuilder sb = new StringBuilder();
        write(root, sb);
        return sb.toString();
    }

    private void write(TreeNode node, StringBuilder sb) {
        sb.append(node.val);
        if (node.left == null && node.right == null) {
            return; // a leaf needs no brackets at all
        }
        sb.append('(');
        if (node.left != null) {
            write(node.left, sb);
        }
        sb.append(')'); // "()" stays when only the right child exists: it marks the missing left child
        if (node.right != null) {
            sb.append('(');
            write(node.right, sb);
            sb.append(')');
        }
    }
}
