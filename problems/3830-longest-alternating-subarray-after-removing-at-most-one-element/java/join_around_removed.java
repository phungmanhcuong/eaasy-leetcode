class Solution {
    public int longestAlternating(int[] nums) {
        int n = nums.length;
        int[] end = new int[n]; // longest alternating run ending at i
        int[] start = new int[n]; // longest alternating run starting at i
        int best = 1;
        for (int i = 0; i < n; i++) {
            if (i == 0 || nums[i] == nums[i - 1]) {
                end[i] = 1;
            } else if (end[i - 1] >= 2 && sign(nums[i - 1] - nums[i - 2]) != sign(nums[i] - nums[i - 1])) {
                end[i] = end[i - 1] + 1; // the direction flips: the run goes on
            } else {
                end[i] = 2;
            }
            best = Math.max(best, end[i]);
        }
        for (int i = n - 1; i >= 0; i--) {
            if (i == n - 1 || nums[i] == nums[i + 1]) {
                start[i] = 1;
            } else if (start[i + 1] >= 2 && sign(nums[i + 1] - nums[i]) != sign(nums[i + 2] - nums[i + 1])) {
                start[i] = start[i + 1] + 1;
            } else {
                start[i] = 2;
            }
        }
        for (int i = 1; i + 1 < n; i++) { // remove nums[i]
            int mid = sign(nums[i + 1] - nums[i - 1]); // the new comparison across the gap
            if (mid == 0) {
                continue;
            }
            int left = end[i - 1] >= 2 && sign(nums[i - 1] - nums[i - 2]) == mid ? 1 : end[i - 1];
            int right = start[i + 1] >= 2 && sign(nums[i + 2] - nums[i + 1]) == mid ? 1 : start[i + 1];
            best = Math.max(best, left + right);
        }
        return best;
    }

    private int sign(int x) {
        return Integer.signum(x);
    }
}
