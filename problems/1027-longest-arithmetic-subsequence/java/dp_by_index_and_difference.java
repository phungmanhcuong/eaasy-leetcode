class Solution {
    public int longestArithSeqLength(int[] nums) {
        int n = nums.length;
        int best = 2;
        // length[i][d + 500]: longest arithmetic subsequence ending at index i with common difference d
        int[][] length = new int[n][1001];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                int d = nums[i] - nums[j] + 500; // values are 0..500, so differences are -500..500
                length[i][d] = Math.max(length[i][d], Math.max(length[j][d], 1) + 1); // extend, or start a pair
                best = Math.max(best, length[i][d]);
            }
        }
        return best;
    }
}
