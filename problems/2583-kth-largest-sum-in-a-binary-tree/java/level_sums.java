class Solution {
    public long kthLargestLevelSum(TreeNode root, int k) {
        List<Long> sums = new ArrayList<>();
        List<TreeNode> level = new ArrayList<>();
        level.add(root);
        while (!level.isEmpty()) {
            long s = 0;
            List<TreeNode> next = new ArrayList<>();
            for (TreeNode v : level) {
                s += v.val;
                if (v.left != null) {
                    next.add(v.left);
                }
                if (v.right != null) {
                    next.add(v.right);
                }
            }
            sums.add(s);
            level = next;
        }
        if (sums.size() < k) {
            return -1;
        }
        sums.sort(Collections.reverseOrder());
        return sums.get(k - 1);
    }
}
