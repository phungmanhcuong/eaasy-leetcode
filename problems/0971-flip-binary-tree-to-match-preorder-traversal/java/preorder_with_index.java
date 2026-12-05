class Solution {
    private int index;
    private int[] voyage;
    private List<Integer> flipped;

    public List<Integer> flipMatchVoyage(TreeNode root, int[] voyage) {
        this.voyage = voyage;
        index = 0;
        flipped = new ArrayList<>();
        return visit(root) ? flipped : List.of(-1);
    }

    private boolean visit(TreeNode node) {
        if (node == null) {
            return true;
        }
        if (node.val != voyage[index++]) {
            return false; // this node must be the next value of the voyage
        }
        if (node.left != null && node.left.val != voyage[index]) {
            flipped.add(node.val); // the left child cannot come next: the only hope is to visit the right first
            return visit(node.right) && visit(node.left);
        }
        return visit(node.left) && visit(node.right);
    }
}
