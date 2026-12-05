class Solution {
    public boolean[] isArraySpecial(int[] nums, int[][] queries) {
        int n = nums.length;
        int[] bad = new int[n]; // bad[i]: bad pairs among (0,1), ..., (i-1, i)
        for (int i = 1; i < n; i++) {
            bad[i] = bad[i - 1] + (nums[i] % 2 == nums[i - 1] % 2 ? 1 : 0);
        }
        boolean[] res = new boolean[queries.length];
        for (int q = 0; q < queries.length; q++) {
            res[q] = bad[queries[q][1]] - bad[queries[q][0]] == 0; // no bad pair inside the range
        }
        return res;
    }
}
