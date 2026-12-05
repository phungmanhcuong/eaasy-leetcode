class Solution {
    public int subarraysWithKDistinct(int[] nums, int k) {
        int n = nums.length;
        int[] countWide = new int[n + 1]; // window [wide, right]: at most k distinct values
        int[] countNarrow = new int[n + 1]; // window [narrow, right]: at most k - 1 distinct values
        int distinctWide = 0;
        int distinctNarrow = 0;
        int wide = 0;
        int narrow = 0;
        int total = 0;
        for (int right = 0; right < n; right++) {
            int x = nums[right];
            if (countWide[x]++ == 0) {
                distinctWide++;
            }
            if (countNarrow[x]++ == 0) {
                distinctNarrow++;
            }
            while (distinctWide > k) {
                if (--countWide[nums[wide++]] == 0) {
                    distinctWide--;
                }
            }
            while (distinctNarrow > k - 1) {
                if (--countNarrow[nums[narrow++]] == 0) {
                    distinctNarrow--;
                }
            }
            total += narrow - wide; // starts in [wide, narrow) give exactly k distinct values
        }
        return total;
    }
}
