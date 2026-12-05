class Solution {
    public int[] minDifference(int[] nums, int[][] queries) {
        int n = nums.length;
        int[][] count = new int[n + 1][101]; // count[i][v]: copies of v among nums[0..i-1]
        for (int i = 0; i < n; i++) {
            count[i + 1] = count[i].clone();
            count[i + 1][nums[i]]++;
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            int l = queries[q][0];
            int r = queries[q][1];
            int prev = -1;
            int best = Integer.MAX_VALUE;
            for (int v = 1; v <= 100; v++) { // the values present in nums[l..r], in increasing order
                if (count[r + 1][v] - count[l][v] > 0) {
                    if (prev != -1) {
                        best = Math.min(best, v - prev);
                    }
                    prev = v;
                }
            }
            res[q] = best == Integer.MAX_VALUE ? -1 : best; // -1: only one distinct value
        }
        return res;
    }
}
