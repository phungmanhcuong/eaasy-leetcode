class Solution {
    public boolean leafSimilar(TreeNode root1, TreeNode root2) {
        List<Integer> a = new ArrayList<>();
        List<Integer> b = new ArrayList<>();
        leaves(root1, a);
        leaves(root2, b);
        return a.equals(b);
    }

    private void leaves(TreeNode node, List<Integer> out) {
        if (node == null) {
            return;
        }
        if (node.left == null && node.right == null) {
            out.add(node.val);
        }
        leaves(node.left, out); // left before right: the leaves come out in left-to-right order
        leaves(node.right, out);
    }
}
