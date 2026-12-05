class Solution {
    public TreeNode constructMaximumBinaryTree(int[] nums) {
        return build(nums, 0, nums.length - 1);
    }

    private TreeNode build(int[] nums, int lo, int hi) {
        if (lo > hi) {
            return null;
        }
        int best = lo;
        for (int i = lo + 1; i <= hi; i++) {
            if (nums[i] > nums[best]) {
                best = i;
            }
        }
        TreeNode node = new TreeNode(nums[best]); // the maximum of the range is its root
        node.left = build(nums, lo, best - 1);
        node.right = build(nums, best + 1, hi);
        return node;
    }
}
