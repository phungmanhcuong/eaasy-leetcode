class Solution {
    public TreeNode reverseOddLevels(TreeNode root) {
        List<TreeNode> level = new ArrayList<>();
        level.add(root);
        for (int depth = 0; !level.isEmpty(); depth++) {
            if (depth % 2 == 1) { // reverse the values on odd levels
                for (int i = 0, j = level.size() - 1; i < j; i++, j--) {
                    int t = level.get(i).val;
                    level.get(i).val = level.get(j).val;
                    level.get(j).val = t;
                }
            }
            List<TreeNode> next = new ArrayList<>();
            for (TreeNode v : level) {
                if (v.left != null) { // the tree is perfect: both children or none
                    next.add(v.left);
                    next.add(v.right);
                }
            }
            level = next;
        }
        return root;
    }
}
