class Solution {
    public long[] countStableSubarrays(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] start = new int[n]; // where the non-decreasing run through j begins
        int[] end = new int[n]; // where it ends
        long[] pre = new long[n + 1]; // pre[j + 1]: sum over i <= j of (i - start[i] + 1)
        for (int j = 0; j < n; j++) {
            start[j] = j > 0 && nums[j - 1] <= nums[j] ? start[j - 1] : j;
            pre[j + 1] = pre[j] + (j - start[j] + 1);
        }
        for (int j = n - 1; j >= 0; j--) {
            end[j] = j + 1 < n && nums[j] <= nums[j + 1] ? end[j + 1] : j;
        }
        long[] res = new long[queries.length];
        for (int t = 0; t < queries.length; t++) {
            int l = queries[t][0];
            int r = queries[t][1];
            int e = Math.min(end[l], r); // the part of l's run inside the query
            long len = e - l + 1;
            long first = len * (len + 1) / 2; // these can only start from l onwards
            long rest = e < r ? pre[r + 1] - pre[e + 1] : 0; // later runs are whole inside
            res[t] = first + rest;
        }
        return res;
    }
}
