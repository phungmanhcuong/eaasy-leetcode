class Solution {
    public int minCost(int[] nums, int k) {
        int n = nums.length;
        long[] best = new long[n + 1]; // best[i]: cheapest split of nums[0..i-1]
        for (int i = 1; i <= n; i++) {
            int[] count = new int[n];
            int trimmed = 0; // length of the last piece after removing numbers that appear once
            best[i] = Long.MAX_VALUE;
            for (int j = i - 1; j >= 0; j--) { // the last piece is nums[j..i-1]
                int c = ++count[nums[j]];
                if (c == 2) {
                    trimmed += 2; // both copies now count
                } else if (c > 2) {
                    trimmed += 1;
                }
                best[i] = Math.min(best[i], best[j] + k + trimmed);
            }
        }
        return (int) best[n];
    }
}
