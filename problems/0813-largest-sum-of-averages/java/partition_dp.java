class Solution {
    public double largestSumOfAverages(int[] nums, int k) {
        int n = nums.length;
        double[] prefix = new double[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }
        double[] best = new double[n + 1]; // best[i]: best score of nums[0..i) with the groups allowed so far
        for (int i = 1; i <= n; i++) {
            best[i] = prefix[i] / i; // one group
        }
        for (int groups = 2; groups <= k; groups++) {
            for (int i = n; i >= groups; i--) { // downwards: best[j] for j < i still belongs to the previous round
                for (int j = groups - 1; j < i; j++) { // the last group is nums[j..i)
                    best[i] = Math.max(best[i], best[j] + (prefix[i] - prefix[j]) / (i - j));
                }
            }
        }
        return best[n];
    }
}
