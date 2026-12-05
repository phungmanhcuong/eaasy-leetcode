class Solution {
    private int[] a;
    private Integer[][] memo;

    public int maxCoins(int[] nums) {
        int n = nums.length;
        a = new int[n + 2];
        a[0] = a[n + 1] = 1;
        System.arraycopy(nums, 0, a, 1, n);
        memo = new Integer[n + 2][n + 2];
        return best(0, n + 1);
    }

    /** Most coins from bursting every balloon strictly between l and r. */
    private int best(int l, int r) {
        if (r - l < 2) {
            return 0; // nothing in between
        }
        if (memo[l][r] != null) {
            return memo[l][r];
        }
        int res = 0;
        for (int k = l + 1; k < r; k++) { // k is burst last: its neighbours are then l and r
            res = Math.max(res, best(l, k) + a[l] * a[k] * a[r] + best(k, r));
        }
        memo[l][r] = res;
        return res;
    }
}
