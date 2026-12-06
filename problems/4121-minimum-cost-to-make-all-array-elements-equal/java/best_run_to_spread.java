class Solution {
    public long minCost(int[] nums) {
        int n = nums.length;
        long best = Long.MAX_VALUE;
        int i = 0;
        while (i < n) {
            int j = i;
            while (j + 1 < n && nums[j + 1] == nums[i]) {
                j++; // the run of equal values is nums[i .. j]
            }
            if (i == 0 && j == n - 1) {
                return 0; // already all equal
            }
            long v = nums[i];
            boolean leftOk = i == 0 || (i >= 1 && i <= n - 2); // nothing on the left, or a prefix operation at i
            boolean rightOk = j == n - 1 || (j >= 1 && j <= n - 2); // nothing on the right, or a suffix operation at j
            if (leftOk && rightOk) {
                long cost = (i == 0 ? 0 : (long) i * v) + (j == n - 1 ? 0 : (long) (n - 1 - j) * v);
                best = Math.min(best, cost);
            }
            i = j + 1;
        }
        return best;
    }
}
