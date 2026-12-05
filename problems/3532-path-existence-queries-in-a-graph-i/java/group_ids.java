class Solution {
    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        int[] group = new int[n];
        for (int i = 1; i < n; i++) {
            group[i] = group[i - 1] + (nums[i] - nums[i - 1] > maxDiff ? 1 : 0); // a big gap starts a new group
        }
        boolean[] res = new boolean[queries.length];
        for (int t = 0; t < queries.length; t++) {
            res[t] = group[queries[t][0]] == group[queries[t][1]];
        }
        return res;
    }
}
