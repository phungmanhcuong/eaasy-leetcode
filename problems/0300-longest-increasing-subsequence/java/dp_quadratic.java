class Solution {
    public int lengthOfLIS(int[] nums) {
        int n = nums.length;
        int[] best = new int[n]; // best[i]: length of the longest increasing subsequence that ends at index i
        int res = 0;
        for (int i = 0; i < n; i++) {
            best[i] = 1; // the element alone
            for (int j = 0; j < i; j++) {
                if (nums[j] < nums[i]) {
                    best[i] = Math.max(best[i], best[j] + 1); // extend a subsequence that ends at j
                }
            }
            res = Math.max(res, best[i]);
        }
        return res;
    }
}
