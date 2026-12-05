class Solution {
    public int partitionDisjoint(int[] nums) {
        int n = nums.length;
        int[] minRight = new int[n]; // minRight[i]: smallest value in nums[i..]
        minRight[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            minRight[i] = Math.min(nums[i], minRight[i + 1]);
        }
        int maxLeft = Integer.MIN_VALUE;
        for (int i = 0; i + 1 < n; i++) {
            maxLeft = Math.max(maxLeft, nums[i]);
            if (maxLeft <= minRight[i + 1]) {
                return i + 1; // the first valid cut gives the shortest left part
            }
        }
        return n; // not reached: a valid partition is guaranteed
    }
}
