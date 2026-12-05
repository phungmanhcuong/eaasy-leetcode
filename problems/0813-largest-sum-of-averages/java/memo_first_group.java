class Solution {
    private double[] prefix;
    private double[][] memo;
    private int n;

    public double largestSumOfAverages(int[] nums, int k) {
        n = nums.length;
        prefix = new double[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        memo = new double[n][k + 1];
        return solve(0, k);
    }

    /** Best score of nums[start..] using at most `groups` groups. */
    private double solve(int start, int groups) {
        if (groups == 1) {
            return (prefix[n] - prefix[start]) / (n - start);
        }
        if (memo[start][groups] > 0) {
            return memo[start][groups];
        }
        double best = (prefix[n] - prefix[start]) / (n - start); // use fewer groups than allowed
        for (int end = start + 1; end < n; end++) { // the first group is nums[start..end)
            best = Math.max(best, (prefix[end] - prefix[start]) / (end - start) + solve(end, groups - 1));
        }
        memo[start][groups] = best;
        return best;
    }
}
