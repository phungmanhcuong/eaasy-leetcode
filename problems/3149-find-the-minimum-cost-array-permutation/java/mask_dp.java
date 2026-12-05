class Solution {
    private int n;
    private int[] nums;
    private Integer[][] memo;

    public int[] findPermutation(int[] nums) {
        this.n = nums.length;
        this.nums = nums;
        memo = new Integer[1 << n][n];
        int[] res = new int[n];
        int mask = 1; // 0 goes first
        int last = 0;
        for (int i = 1; i < n; i++) {
            int target = cost(mask, last);
            for (int next = 0; next < n; next++) { // the smallest next number that keeps the best cost
                if ((mask >> next & 1) == 0
                        && Math.abs(last - nums[next]) + cost(mask | 1 << next, next) == target) {
                    res[i] = next;
                    mask |= 1 << next;
                    last = next;
                    break;
                }
            }
        }
        return res;
    }

    /** Cheapest cost to place the numbers not in mask, given that `last` was placed most recently. */
    private int cost(int mask, int last) {
        if (mask == (1 << n) - 1) {
            return Math.abs(last - nums[0]); // close the cycle back to the first number (0)
        }
        if (memo[mask][last] != null) {
            return memo[mask][last];
        }
        int best = Integer.MAX_VALUE;
        for (int next = 0; next < n; next++) {
            if ((mask >> next & 1) == 0) {
                best = Math.min(best, Math.abs(last - nums[next]) + cost(mask | 1 << next, next));
            }
        }
        return memo[mask][last] = best;
    }
}
